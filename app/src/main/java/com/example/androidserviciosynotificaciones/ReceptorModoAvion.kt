package com.example.androidserviciosynotificaciones

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.widget.Toast

/**
 * Ejercicio 8: Receptor para detectar cambios de estado del sistema (Modo Avión).
 */
class ReceptorModoAvion : BroadcastReceiver() {
    override fun onReceive(context: Context?, intent: Intent?) {
        if (context == null || intent == null) return

        if (intent.action == Intent.ACTION_AIRPLANE_MODE_CHANGED) {
            // El extra "state" indica si el modo avión se activó (true) o desactivó (false)
            val estadoModoAvion = intent.getBooleanExtra("state", false)
            if (estadoModoAvion) {
                Toast.makeText(context, "Modo avión activado ✈️", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(context, "Modo avión desactivado 📶", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
