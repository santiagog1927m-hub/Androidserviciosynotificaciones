package com.example.androidserviciosynotificaciones

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

/**
 * Ejercicio 5: Actividad de destino abierta al presionar el botón "Ver detalles" en la notificación.
 */
class DetalleActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalle)
    }
}
