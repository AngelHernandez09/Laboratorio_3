package com.angel.laboratorio3.activities

import android.content.Intent
import android.os.Bundle
import android.widget.ListView
import androidx.activity.ComponentActivity
import com.angel.laboratorio3.R
import com.angel.laboratorio3.adapters.EventAdapter
import com.angel.laboratorio3.dataClasses.Events

class EventsActivity: ComponentActivity() {
    val eventsList = listOf(

        // Academic Events
        Events(
            category = "academic",
            name = "Tech Innovation Conference",
            description = "Conference about emerging technologies and software development.",
            date = "2026-06-15",
            time = "09:00 AM",
            location = "https://maps.google.com/?q=University+Auditorium"
        ),

        Events(
            category = "academic",
            name = "Mathematics Workshop",
            description = "Interactive workshop focused on advanced algebra and problem solving.",
            date = "2026-06-18",
            time = "02:00 PM",
            location = "https://maps.google.com/?q=Room+B204"
        ),

        // Cultural Events
        Events(
            category = "cultural",
            name = "International Food Festival",
            description = "Event featuring traditional dishes from different countries.",
            date = "2026-07-02",
            time = "12:00 PM",
            location = "https://maps.google.com/?q=Central+Park"
        ),

        Events(
            category = "cultural",
            name = "Art & Music Night",
            description = "Live music performances and modern art exhibitions.",
            date = "2026-07-10",
            time = "07:00 PM",
            location = "https://maps.google.com/?q=City+Cultural+Center"
        ),

        // Sport Events
        Events(
            category = "sport",
            name = "University Soccer Tournament",
            description = "Interfaculty soccer competition with multiple teams.",
            date = "2026-08-05",
            time = "04:00 PM",
            location = "https://maps.google.com/?q=Main+Stadium"
        ),

        Events(
            category = "sport",
            name = "5K Charity Run",
            description = "Community running event to support local charities.",
            date = "2026-08-12",
            time = "06:30 AM",
            location = "https://maps.google.com/?q=Riverside+Avenue"
        )
    )

    override fun onCreate(savedInstanceState: Bundle?){
        super.onCreate(savedInstanceState)
        setContentView(R.layout.events_activity)

        val categoryName = intent.getStringExtra("categoryName")
        val filteredEvents = filterListByCategory(categoryName!!)
        val eventAdapter = EventAdapter(this, filteredEvents)
        val listView = findViewById<ListView>(R.id.listviewEvent)
        listView.adapter = eventAdapter
        listView.setOnItemClickListener { parent, view, position, id ->
            val selectedEvent = filteredEvents[position]
            val intent = Intent(this, DetailsActivity::class.java).apply {
                putExtra("event", selectedEvent)
            }
            startActivity(intent)
        }
    }

    fun filterListByCategory(category: String): List<Events> {
        return eventsList.filter { it.category == category }
    }
}