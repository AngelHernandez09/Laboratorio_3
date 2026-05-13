package com.angel.laboratorio3.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ListView
import androidx.activity.ComponentActivity
import com.angel.laboratorio3.R
import com.angel.laboratorio3.adapters.CategoryAdapter
import com.angel.laboratorio3.dataClasses.Category
import kotlin.jvm.java

class MainActivity : ComponentActivity() {
    var categoryList = listOf(
        Category("Academic", "Description", R.drawable.academic),
        Category("Cultural", "Description", R.drawable.cultural),
        Category("Sport", "Description", R.drawable.sport)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.main_activity)

        val categoryAdapter = CategoryAdapter(this, categoryList)
        val listView = findViewById<ListView>(R.id.listviewCategory)
        listView.adapter = categoryAdapter
//        listView.setOnItemClickListener { _, _, position, _ ->
//            val selectedCategory = categoryList[position]
//            val intent = Intent(this, EventsActivity::class.java).apply {
//                putExtra("categoryName", selectedCategory.name)
//            }
//            startActivity(intent)
//        }
    }
}
