package com.example.androidserviciosynotificaciones

import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.util.Log

/**
 * Ejercicio 1: Ejecutar código en segundo plano sin bloquear la interfaz.
 * Servicio que inicia un hilo secundario para contar del 1 al 10 con pausa de 1 segundo.
 */
class ServicioContador : Service() {

    private var hiloContador: Thread? = null
    @Volatile
    private var isRunning = false

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        Log.d("ServicioContador", "Servicio iniciado")
        isRunning = true

        // Crear e iniciar el hilo secundario para no bloquear la UI
        hiloContador = Thread {
            for (i in 1..10) {
                if (!isRunning) break // Salir si el servicio fue detenido

                Log.d("ServicioContador", "Valor: $i")

                try {
                    Thread.sleep(1000) // Pausa de 1 segundo
                } catch (e: InterruptedException) {
                    Log.d("ServicioContador", "Hilo interrumpido")
                    break
                }
            }
            Log.d("ServicioContador", "Conteo finalizado")
            stopSelf() // Detener el servicio automáticamente al terminar
        }

        hiloContador?.start()

        return START_NOT_STICKY
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("ServicioContador", "onDestroy: Deteniendo servicio e hilo")
        isRunning = false
        hiloContador?.interrupt() // Interrumpir el hilo correctamente si sigue en sleep
    }

    override fun onBind(intent: Intent?): IBinder? {
        return null // No utilizamos binding
    }
}
