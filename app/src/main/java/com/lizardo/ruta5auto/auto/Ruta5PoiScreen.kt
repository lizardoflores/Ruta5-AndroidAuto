package com.lizardo.ruta5auto.auto

import android.content.Intent
import android.net.Uri
import androidx.car.app.CarContext
import androidx.car.app.CarToast
import androidx.car.app.Screen
import androidx.car.app.model.Action
import androidx.car.app.model.ActionStrip
import androidx.car.app.model.CarLocation
import androidx.car.app.model.ItemList
import androidx.car.app.model.Metadata
import androidx.car.app.model.Place
import androidx.car.app.model.PlaceListMapTemplate
import androidx.car.app.model.PlaceMarker
import androidx.car.app.model.Row
import androidx.car.app.model.Template
import com.lizardo.ruta5auto.data.PoiRepository

class Ruta5PoiScreen(carContext: CarContext) : Screen(carContext) {

    private var filtroSentido: String? = null // null = Todos, "Norte-Sur", "Sur-Norte"

    override fun onGetTemplate(): Template {
        val allPois = PoiRepository.loadPois(carContext)
        val filtered = if (filtroSentido == null) {
            allPois
        } else {
            allPois.filter { it.sentido.equals(filtroSentido, ignoreCase = true) }
        }

        val listBuilder = ItemList.Builder()
        // Android Auto limita la cantidad visible de filas por seguridad (máximo 6 en algunos hosts)
        val itemsToShow = filtered.take(6)

        if (itemsToShow.isEmpty()) {
            listBuilder.setNoItemsMessage("Sin paradas para este filtro")
        } else {
            itemsToShow.forEach { poi ->
                val place = Place.Builder(CarLocation.create(poi.lat, poi.lng))
                    .setMarker(PlaceMarker.Builder().build())
                    .build()

                val row = Row.Builder()
                    .setTitle(poi.lugar)
                    .addText("Km ${poi.km} • ${poi.tipoParada} (${poi.sentido})")
                    .setBrowsable(true)
                    .setMetadata(Metadata.Builder().setPlace(place).build())
                    .setOnClickListener {
                        abrirNavegacion(poi.lat, poi.lng, poi.lugar)
                    }
                    .build()

                listBuilder.addItem(row)
            }
        }

        val titulo = when (filtroSentido) {
            "Norte-Sur" -> "Ruta 5 (Norte-Sur)"
            "Sur-Norte" -> "Ruta 5 (Sur-Norte)"
            else -> "Ruta 5 (Todas)"
        }

        val actionStrip = ActionStrip.Builder()
            .addAction(
                Action.Builder()
                    .setTitle(if (filtroSentido == null) "N-S" else if (filtroSentido == "Norte-Sur") "S-N" else "Todas")
                    .setOnClickListener {
                        filtroSentido = when (filtroSentido) {
                            null -> "Norte-Sur"
                            "Norte-Sur" -> "Sur-Norte"
                            else -> null
                        }
                        invalidate()
                    }
                    .build()
            )
            .build()

        return PlaceListMapTemplate.Builder()
            .setTitle(titulo)
            .setHeaderAction(Action.APP_ICON)
            .setActionStrip(actionStrip)
            .setItemList(listBuilder.build())
            .build()
    }

    private fun abrirNavegacion(lat: Double, lng: Double, nombre: String) {
        val uri = Uri.parse("geo:$lat,$lng?q=$lat,$lng(${Uri.encode(nombre)})")
        val intent = Intent(CarContext.ACTION_NAVIGATE, uri)
        try {
            carContext.startCarApp(intent)
        } catch (e: Exception) {
            CarToast.makeText(carContext, "No se encontró app de navegación", CarToast.LENGTH_SHORT).show()
        }
    }
}
