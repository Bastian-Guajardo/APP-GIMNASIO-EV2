package com.example.migym

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    private lateinit var txtDetalleNombre: TextView
    private lateinit var txtDetalleGrupo: TextView
    private lateinit var txtDetalleSeries: TextView
    private lateinit var txtDetalleDescanso: TextView
    private lateinit var btnQuitarEjercicio: Button
    private lateinit var btnVolverLista: Button

    private var nombreEjercicio: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        // Enlazamos las vistas del layout con findViewById
        txtDetalleNombre = findViewById(R.id.txtDetalleNombre)
        txtDetalleGrupo = findViewById(R.id.txtDetalleGrupo)
        txtDetalleSeries = findViewById(R.id.txtDetalleSeries)
        txtDetalleDescanso = findViewById(R.id.txtDetalleDescanso)
        btnQuitarEjercicio = findViewById(R.id.btnQuitarEjercicio)
        btnVolverLista = findViewById(R.id.btnVolverLista)

        // Recibimos los datos enviados por la pantalla de la lista usando getStringExtra y getIntExtra
        nombreEjercicio = intent.getStringExtra("NOMBRE") ?: ""
        val grupo = intent.getStringExtra("GRUPO") ?: "General"
        val series = intent.getIntExtra("SERIES", 0)
        val descanso = intent.getStringExtra("DESCANSO") ?: "60 seg"

        txtDetalleNombre.text = nombreEjercicio
        txtDetalleGrupo.text = grupo
        txtDetalleSeries.text = "$series series completadas/programadas"
        txtDetalleDescanso.text = descanso
    }

    // Funcion vinculada mediante android:onClick en el XML para quitar el ejercicio
    fun onQuitarEjercicioClick(view: View) {
        MisEjercicios.quitar(nombreEjercicio)
        Toast.makeText(this, "Se quitó: $nombreEjercicio", Toast.LENGTH_SHORT).show()
        finish()
    }

    // Funcion vinculada mediante android:onClick en el XML para volver a la lista
    fun onVolverListaClick(view: View) {
        finish()
    }
}
