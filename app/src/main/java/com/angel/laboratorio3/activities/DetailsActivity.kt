package com.angel.laboratorio3.activities

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.core.net.toUri
import com.angel.laboratorio3.R
import com.angel.laboratorio3.dataClasses.Events

class DetailsActivity: ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.details_activity)

        @Suppress("DEPRECATION")
        val event = intent
            .getSerializableExtra("event") as? Events

        val btnMap = findViewById<TextView>(R.id.btnMap)
        val location: Uri

        if (event != null) {
            findViewById<TextView>(R.id.tvNombreEvento).text = event.name
            findViewById<TextView>(R.id.tvFecha).text = event.date
            findViewById<TextView>(R.id.tvHora).text = event.time
            findViewById<TextView>(R.id.tvDetalleEventos).text = event.description
            location = event.location.toUri()

            btnMap.setOnClickListener {
                val intent = Intent(Intent.ACTION_VIEW, location)
                startActivity(intent)
            }
        }


    }
}