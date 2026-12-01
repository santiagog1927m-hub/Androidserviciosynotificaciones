package com.example.androidserviciosynotificaciones

import android.app.NotificationManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.widget.Toast

/**
 * Ejercicio 5: BroadcastReceiver que se ejecuta al presionar la acción "Cancelar" en la notificación.
 * Cancela la notificación con ID 1001 y muestra un mensaje al usuario.
 */
class CancelarReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val notificationManager =
            context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        // Cancelar la notificación activa (usamos ID 1001)
        notificationManager.cancel(1001)

        Toast.makeText(context, "Notificación cancelada por el usuario", Toast.LENGTH_SHORT).show()
    }
}
