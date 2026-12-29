package com.lizardo.ruta5auto.auto

import android.content.Intent
import androidx.car.app.Screen
import androidx.car.app.Session

class Ruta5Session : Session() {
    override fun onCreateScreen(intent: Intent): Screen {
        return Ruta5PoiScreen(carContext)
    }
}
