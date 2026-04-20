package com.example.firebasecloudmessenging

import android.os.Handler
import android.os.Looper
import android.util.Log
import android.widget.Toast
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage

class MyFirebaseMessagingService : FirebaseMessagingService() {

    override fun onMessageReceived(remoteMessage: RemoteMessage) {
        super.onMessageReceived(remoteMessage)

        Log.d("FCM_TEST", "Mensaje recibido de: ${remoteMessage.from}")

        // 1. Extraemos la información de la notificación
        remoteMessage.notification?.let {
            val titulo = it.title
            val cuerpo = it.body

            Log.d("FCM_TEST", "Notificación: $titulo - $cuerpo")

            // 2. IMPORTANTE: Como onMessageReceived corre en segundo plano,
            // necesitamos usar un Handler para mostrar el Toast en la interfaz (hilo principal).
            Handler(Looper.getMainLooper()).post {
                Toast.makeText(
                    baseContext,
                    "Mensaje de Firebase: $titulo\n$cuerpo",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

    override fun onNewToken(token: String) {
        super.onNewToken(token)
        Log.d("FCM_TOKEN", "Nuevo Token generado: $token")
    }
}