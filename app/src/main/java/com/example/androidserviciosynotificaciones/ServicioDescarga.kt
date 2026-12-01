package com.example.androidserviciosynotificaciones

import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.util.Log

/**
 * Ejercicio 3: Simular una tarea larga (descarga de 10 archivos) sin bloquear la interfaz de usuario.
 */
class ServicioDescarga : Service() {

    private var hiloDescarga: Thread? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        Log.d("ServicioDescarga", "Iniciando descarga simulada...")

        hiloDescarga = Thread {
            for (i in 1..10) {
                try {
                    Thread.sleep(1000) // Simular 1 segundo de tiempo por archivo
                    Log.d("ServicioDescarga", "Archivo descargado: $i de 10")
                } catch (e: InterruptedException) {
                    Log.d("ServicioDescarga", "Descarga cancelada o interrumpida")
                    break
                }
            }
            Log.d("ServicioDescarga", "Descarga completada")
            stopSelf() // Detener el servicio al finalizar la tarea
        }

        hiloDescarga?.start()

        return START_NOT_STICKY
    }

    override fun onDestroy() {
        super.onDestroy()
        hiloDescarga?.interrupt()
    }

    override fun onBind(intent: Intent?): IBinder? {
        return null
    }
}
