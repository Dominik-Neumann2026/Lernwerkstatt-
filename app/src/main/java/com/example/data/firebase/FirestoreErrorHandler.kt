package com.example.data.firebase

import android.util.Log
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import org.json.JSONObject

enum class OperationType(val value: String) {
    CREATE("create"),
    UPDATE("update"),
    DELETE("delete"),
    LIST("list"),
    GET("get"),
    WRITE("write")
}

fun handleFirestoreError(
    exception: Throwable,
    operationType: OperationType,
    path: String?
) {
    val user = Firebase.auth.currentUser
    val providerInfo = user?.providerData?.map { info ->
        mapOf(
            "providerId" to info.providerId,
            "displayName" to info.displayName,
            "email" to info.email,
            "photoUrl" to info.photoUrl?.toString()
        )
    }.orEmpty()

    val payload = JSONObject().apply {
        put("error", exception.message ?: exception.toString())
        put("operationType", operationType.value)
        put("path", path ?: "")
        put("authInfo", JSONObject().apply {
            put("userId", user?.uid ?: JSONObject.NULL)
            put("email", user?.email ?: JSONObject.NULL)
            put("emailVerified", user?.isEmailVerified ?: false)
            put("isAnonymous", user?.isAnonymous ?: false)
            put("providerCount", providerInfo.size)
        })
    }

    Log.e("FirestoreError", "Firestore error: $payload", exception)
}
