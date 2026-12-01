package com.example.androidserviciosynotificaciones

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.pm.PackageManager
import android.graphics.BitmapFactory
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity() {

    private val CHANNEL_ID = "canal_ejercicios_sena"

    // Broadcast Receivers dinámicos (Ejercicios 7 y 8)
    private val receptorCargador = ReceptorCargador()
    private val receptorModoAvion = ReceptorModoAvion()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Crear canal de notificaciones (Requerido para Android 8.0+)
        crearCanalNotificacion()

        // Solicitar permiso de notificaciones en Android 13+
        solicitarPermisoNotificacion()

        // Registrar Receptores en tiempo de ejecución (Ejercicios 7 y 8)
        registrarReceivers()

        // Configurar botones e interacciones
        setupEjercicio1()
        setupEjercicio2()
        setupEjercicio3()
        setupEjercicio4()
        setupEjercicio5()
        setupEjercicio6()
    }

    // =========================================================================
    // EJERCICIO 1: Iniciar y detener ServicioContador
    // =========================================================================
    private fun setupEjercicio1() {
        val btnStart: Button = findViewById(R.id.btnStartContador)
        val btnStop: Button = findViewById(R.id.btnStopContador)

        btnStart.setOnClickListener {
            val intent = Intent(this, ServicioContador::class.java)
            startService(intent)
            Toast.makeText(this, "Servicio Contador Iniciado", Toast.LENGTH_SHORT).show()
        }

        btnStop.setOnClickListener {
            val intent = Intent(this, ServicioContador::class.java)
            stopService(intent)
            Toast.makeText(this, "Servicio Contador Detenido", Toast.LENGTH_SHORT).show()
        }
    }

    // =========================================================================
    // EJERCICIO 2: Enviar número mediante Intent a ServicioOperacion (Factorial)
    // =========================================================================
    private fun setupEjercicio2() {
        val btnFactorial: Button = findViewById(R.id.btnFactorial)

        btnFactorial.setOnClickListener {
            val intent = Intent(this, ServicioOperacion::class.java)
            // Enviar el número 5 según pide la guía
            intent.putExtra("numero", 5)
            startService(intent)
            Toast.makeText(this, "Enviado número 5 a ServicioOperacion (Factorial)", Toast.LENGTH_SHORT).show()
        }
    }

    // =========================================================================
    // EJERCICIO 3: Simular tarea larga con ServicioDescarga
    // =========================================================================
    private fun setupEjercicio3() {
        val btnStartDescarga: Button = findViewById(R.id.btnStartDescarga)

        btnStartDescarga.setOnClickListener {
            val intent = Intent(this, ServicioDescarga::class.java)
            startService(intent)
            Toast.makeText(this, "Simulación de descarga iniciada", Toast.LENGTH_SHORT).show()
        }
    }

    // =========================================================================
    // EJERCICIO 4: Enviar parámetro desde EditText para calcular su cuadrado
    // =========================================================================
    private fun setupEjercicio4() {
        val etNumero: EditText = findViewById(R.id.etNumeroCuadrado)
        val btnCalcular: Button = findViewById(R.id.btnCalcularCuadrado)

        btnCalcular.setOnClickListener {
            val texto = etNumero.text.toString()
            if (texto.isNotEmpty()) {
                val valor = texto.toDouble()
                val intent = Intent(this, ServicioOperacion::class.java)
                intent.putExtra("numero_double", valor)
                startService(intent)
                Toast.makeText(this, "Enviado $valor a ServicioOperacion (Cuadrado)", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Por favor ingrese un número", Toast.LENGTH_SHORT).show()
            }
        }
    }

    // =========================================================================
    // EJERCICIO 5: Notificación con dos acciones (Ver detalles / Cancelar)
    // =========================================================================
    private fun setupEjercicio5() {
        val btnNotificacionAcciones: Button = findViewById(R.id.btnNotificacionAcciones)

        btnNotificacionAcciones.setOnClickListener {
            // 1. PendingIntent para "Ver detalles" -> Abre DetalleActivity
            val intentDetalles = Intent(this, DetalleActivity::class.java)
            val pendingIntentDetalles = PendingIntent.getActivity(
                this,
                0,
                intentDetalles,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )

            // 2. PendingIntent para "Cancelar" -> Ejecuta CancelarReceiver
            val intentCancelar = Intent(this, CancelarReceiver::class.java)
            val pendingIntentCancelar = PendingIntent.getBroadcast(
                this,
                1,
                intentCancelar,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )

            // 3. Construir la notificación con addAction()
            val builder = NotificationCompat.Builder(this, CHANNEL_ID)
                .setSmallIcon(R.drawable.ic_launcher_foreground)
                .setContentTitle("Ejercicio 5: Notificación Interactiva")
                .setContentText("Elige una opción:")
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .addAction(R.drawable.ic_launcher_foreground, "Ver detalles", pendingIntentDetalles)
                .addAction(R.drawable.ic_launcher_foreground, "Cancelar", pendingIntentCancelar)
                .setAutoCancel(true)

            val notificationManager = getSystemService(NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.notify(1001, builder.build())
        }
    }

    // =========================================================================
    // EJERCICIO 6: Notificación con estilo BigPictureStyle
    // =========================================================================
    private fun setupEjercicio6() {
        val btnBigPicture: Button = findViewById(R.id.btnNotificacionBigPicture)

        btnBigPicture.setOnClickListener {
            // Cargar una imagen bitmap desde los recursos
            val bitmap = BitmapFactory.decodeResource(resources, R.drawable.ic_launcher_background)

            val bigPictureStyle = NotificationCompat.BigPictureStyle()
                .bigPicture(bitmap)
                .setBigContentTitle("Notificación con Imagen Grande")
                .setSummaryText("Demostración de BigPictureStyle - Ejercicio 6")

            val builder = NotificationCompat.Builder(this, CHANNEL_ID)
                .setSmallIcon(R.drawable.ic_launcher_foreground)
                .setContentTitle("Ejercicio 6: Imagen Grande")
                .setContentText("Despliega la notificación para ver la imagen.")
                .setStyle(bigPictureStyle)
                .setPriority(NotificationCompat.PRIORITY_HIGH)

            val notificationManager = getSystemService(NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.notify(1002, builder.build())
        }
    }

    // =========================================================================
    // CONFIGURACIÓN DE CANAL DE NOTIFICACIÓN Y RECEIVERS
    // =========================================================================
    private fun crearCanalNotificacion() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val nombre = "Canal Ejercicios SENA"
            val descripcion = "Canal para notificaciones de los ejercicios prácticos"
            val importancia = NotificationManager.IMPORTANCE_DEFAULT
            val canal = NotificationChannel(CHANNEL_ID, nombre, importancia).apply {
                description = descripcion
            }

            val notificationManager: NotificationManager =
                getSystemService(NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(canal)
        }
    }

    private fun solicitarPermisoNotificacion() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
                != PackageManager.PERMISSION_GRANTED
            ) {
                ActivityCompat.requestPermissions(
                    this,
                    arrayOf(Manifest.permission.POST_NOTIFICATIONS),
                    101
                )
            }
        }
    }

    private fun registrarReceivers() {
        // Ejercicio 7: Registrar eventos de conexión/desconexión del cargador
        val filterCargador = IntentFilter().apply {
            addAction(Intent.ACTION_POWER_CONNECTED)
            addAction(Intent.ACTION_POWER_DISCONNECTED)
        }
        registerReceiver(receptorCargador, filterCargador)

        // Ejercicio 8: Registrar eventos de cambio en Modo Avión
        val filterModoAvion = IntentFilter(Intent.ACTION_AIRPLANE_MODE_CHANGED)
        registerReceiver(receptorModoAvion, filterModoAvion)
    }

    override fun onDestroy() {
        super.onDestroy()
        // Anular registro de receivers para evitar fuga de memoria (memory leak)
        try {
            unregisterReceiver(receptorCargador)
            unregisterReceiver(receptorModoAvion)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
