package com.example.androidserviciosynotificaciones

import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.util.Log

/**
 * Ejercicios 2 y 4: Recibir información mediante Intent y realizar cálculos en un hilo.
 * - Ejercicio 2: Recupera un entero ("numero") y calcula su factorial.
 * - Ejercicio 4: Recupera un Double ("numero_cuadrado" o "numero") y calcula su cuadrado.
 */
class ServicioOperacion : Service() {

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        if (intent != null) {
            // Verificar si el intent trae datos para el Ejercicio 2 (Factorial) o Ejercicio 4 (Cuadrado)
            if (intent.hasExtra("numero_int")) {
                // --- EJERCICIO 2: FACTORIAL ---
                val numero = intent.getIntExtra("numero_int", 0)
                Thread {
                    val resultadoFactorial = calcularFactorial(numero)
                    Log.d("ServicioOperacion", "Factorial de $numero es: $resultadoFactorial")
                    stopSelf()
                }.start()

            } else if (intent.hasExtra("numero_double")) {
                // --- EJERCICIO 4: CUADRADO ---
                val numero = intent.getDoubleExtra("numero_double", 0.0)
                Thread {
                    val resultadoCuadrado = numero * numero
                    Log.d("ServicioOperacion", "El cuadrado de $numero es: $resultadoCuadrado")
                    stopSelf()
                }.start()
            } else if (intent.hasExtra("numero")) {
                // Fallback por si envían con la clave generica "numero"
                val numero = intent.getIntExtra("numero", 0)
                Thread {
                    val resultadoFactorial = calcularFactorial(numero)
                    Log.d("ServicioOperacion", "Factorial de $numero es: $resultadoFactorial")
                    stopSelf()
                }.start()
            }
        }

        return START_NOT_STICKY
    }

    /**
     * Función auxiliar para calcular el factorial de un número entero.
     */
    private fun calcularFactorial(n: Int): Long {
        var factorial: Long = 1
        for (i in 1..n) {
            factorial *= i
        }
        return factorial
    }

    override fun onBind(intent: Intent?): IBinder? {
        return null
    }
}
