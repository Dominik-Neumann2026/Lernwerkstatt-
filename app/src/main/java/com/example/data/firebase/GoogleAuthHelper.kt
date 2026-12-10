package com.example.data.firebase

import android.app.Activity
import android.content.Context
import android.util.Log
import androidx.credentials.ClearCredentialStateRequest
import androidx.credentials.CredentialManager
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import androidx.credentials.GetCredentialResponse
import androidx.credentials.exceptions.GetCredentialCancellationException
import androidx.credentials.exceptions.GetCredentialException
import androidx.credentials.exceptions.NoCredentialException
import com.example.R
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GetSignInWithGoogleOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.android.libraries.identity.googleid.GoogleIdTokenParsingException
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.auth.auth
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext

sealed interface AuthResult {
    data class Success(val user: FirebaseUser) : AuthResult
    data object Cancelled : AuthResult
    data object NoSavedAccount : AuthResult
    data class Error(val message: String) : AuthResult
}

object GoogleAuthHelper {

    private const val TAG = "Auth"

    fun currentUserOrNull(): FirebaseUser? =
        runCatching { Firebase.auth.currentUser }.getOrNull()

    fun authStateFlow(): Flow<FirebaseUser?> = callbackFlow {
        val auth = runCatching { Firebase.auth }.getOrNull()
        if (auth == null) {
            trySend(null)
            awaitClose { }
            return@callbackFlow
        }
        val listener = FirebaseAuth.AuthStateListener { firebaseAuth ->
            trySend(firebaseAuth.currentUser)
        }
        auth.addAuthStateListener(listener)
        awaitClose {
            auth.removeAuthStateListener(listener)
        }
    }

    suspend fun attemptAutoSignIn(activity: Activity): AuthResult {
        val webClientId = resolveWebClientId(activity)
            ?: return AuthResult.Error("Anmelde-Konfiguration fehlt. Bitte erneut versuchen.")

        val credentialManager = CredentialManager.create(activity)
        val googleIdOption = GetGoogleIdOption.Builder()
            .setFilterByAuthorizedAccounts(true)
            .setAutoSelectEnabled(true)
            .setServerClientId(webClientId)
            .build()

        val request = GetCredentialRequest.Builder()
            .addCredentialOption(googleIdOption)
            .build()

        return try {
            val response = credentialManager.getCredential(activity, request)
            handleCredentialResponse(response)
        } catch (e: CancellationException) {
            throw e
        } catch (_: NoCredentialException) {
            AuthResult.NoSavedAccount
        } catch (e: GetCredentialCancellationException) {
            Log.w(TAG, "Auto sign-in cancelled by user", e)
            AuthResult.Cancelled
        } catch (e: GetCredentialException) {
            Log.w(TAG, "Auto sign-in did not complete: ${e.type}", e)
            AuthResult.NoSavedAccount
        } catch (e: Exception) {
            Log.w(TAG, "Auto sign-in failed", e)
            AuthResult.NoSavedAccount
        }
    }

    suspend fun onGoogleSignInClicked(activity: Activity): AuthResult {
        val webClientId = resolveWebClientId(activity)
            ?: return AuthResult.Error("Google-Anmeldung ist noch nicht eingerichtet.")

        val credentialManager = CredentialManager.create(activity)
        val signInWithGoogleOption = GetSignInWithGoogleOption.Builder(webClientId)
            .build()

        val request = GetCredentialRequest.Builder()
            .addCredentialOption(signInWithGoogleOption)
            .build()

        return try {
            val response = credentialManager.getCredential(activity, request)
            handleCredentialResponse(response)
        } catch (e: CancellationException) {
            throw e
        } catch (e: GetCredentialCancellationException) {
            Log.w(TAG, "User cancelled Google sign-in", e)
            AuthResult.Cancelled
        } catch (e: NoCredentialException) {
            Log.w(TAG, "No Google account available on device", e)
            AuthResult.Error("Kein Google-Konto auf diesem Gerät gefunden. Bitte melde ein Google-Konto an.")
        } catch (e: GetCredentialException) {
            Log.e(TAG, "Google sign-in credential error: ${e.type}", e)
            AuthResult.Error("Die Anmeldung hat nicht geklappt. Bitte versuche es noch einmal.")
        } catch (e: Exception) {
            Log.e(TAG, "Unexpected error during Google sign-in", e)
            AuthResult.Error("Anmeldung derzeit nicht möglich. Bitte prüfe deine Internetverbindung.")
        }
    }

    private suspend fun handleCredentialResponse(response: GetCredentialResponse): AuthResult {
        val credential = response.credential
        if (credential is CustomCredential &&
            credential.type == GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL
        ) {
            return try {
                val googleIdTokenCredential = GoogleIdTokenCredential.createFrom(credential.data)
                val firebaseCredential = GoogleAuthProvider.getCredential(
                    googleIdTokenCredential.idToken,
                    null
                )
                val authResult = Firebase.auth.signInWithCredential(firebaseCredential).await()
                val user = authResult.user
                if (user != null) {
                    AuthResult.Success(user)
                } else {
                    AuthResult.Error("Anmeldung konnte nicht abgeschlossen werden.")
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: GoogleIdTokenParsingException) {
                Log.e(TAG, "Failed to parse Google ID token", e)
                AuthResult.Error("Die Anmeldedaten konnten nicht gelesen werden.")
            } catch (e: Exception) {
                Log.e(TAG, "Firebase sign-in with Google credential failed", e)
                AuthResult.Error("Verbindung zur Anmeldung fehlgeschlagen. Bitte erneut versuchen.")
            }
        }
        return AuthResult.Error("Unbekannter Anmeldetyp erhalten.")
    }

    suspend fun signOut(context: Context) {
        withContext(NonCancellable) {
            try {
                Firebase.auth.signOut()
            } catch (e: Exception) {
                Log.e(TAG, "Firebase signOut error", e)
            }
            try {
                val credentialManager = CredentialManager.create(context)
                credentialManager.clearCredentialState(ClearCredentialStateRequest())
            } catch (e: Exception) {
                Log.w(TAG, "clearCredentialState error", e)
            }
        }
    }

    private fun resolveWebClientId(context: Context): String? {
        return runCatching {
            val id = context.getString(R.string.default_web_client_id).trim()
            id.takeIf { it.isNotEmpty() }
        }.getOrNull()
    }
}
