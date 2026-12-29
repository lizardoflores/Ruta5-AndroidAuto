package com.lizardo.ruta5auto

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.lizardo.ruta5auto.data.PoiRepository

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val count = PoiRepository.loadPois(this).size
        val tv = TextView(this).apply {
            text = "Ruta5 Auto activo.\nParadas cargadas: $count\n\nConecta el teléfono a Android Auto para visualizar las paradas en la pantalla del vehículo."
            textSize = 18f
            setPadding(48, 64, 48, 48)
        }
        setContentView(tv)
    }
}
