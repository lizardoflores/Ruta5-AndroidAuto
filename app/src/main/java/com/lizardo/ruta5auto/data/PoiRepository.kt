package com.lizardo.ruta5auto.data

import android.content.Context
import org.json.JSONArray
import java.io.File

object PoiRepository {
    fun loadPois(context: Context): List<PoiItem> {
        val result = mutableListOf<PoiItem>()
        return try {
            val dynamicFile = File(context.filesDir, "auto_pois.json")
            val jsonText = if (dynamicFile.exists() && dynamicFile.length() > 2) {
                dynamicFile.readText()
            } else {
                context.assets.open("pois.json").bufferedReader().use { it.readText() }
            }
            val array = JSONArray(jsonText)
            for (i in 0 until array.length()) {
                val obj = array.getJSONObject(i)
                val lat = obj.optDouble("lat", Double.NaN)
                val lng = obj.optDouble("lng", Double.NaN)
                if (!lat.isFinite() || !lng.isFinite() || (lat == 0.0 && lng == 0.0)) {
                    continue
                }
                result.add(
                    PoiItem(
                        lugar = obj.optString("lugar", "Parada"),
                        tipoParada = obj.optString("tipoParada", "General"),
                        km = obj.optString("km", "-"),
                        lat = lat,
                        lng = lng,
                        sentido = obj.optString("sentido", "Ambos")
                    )
                )
            }
            result
        } catch (e: Exception) {
            emptyList()
        }
    }
}
