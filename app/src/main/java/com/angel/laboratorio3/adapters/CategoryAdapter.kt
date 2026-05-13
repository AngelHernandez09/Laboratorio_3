package com.angel.laboratorio3.adapters

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView
import com.angel.laboratorio3.R
import com.angel.laboratorio3.activities.EventsActivity
import com.angel.laboratorio3.dataClasses.Category

class CategoryAdapter(
    private val context: Context,
    private val categories: List<Category>,
): BaseAdapter() {
    private class ViewHolder(view: View) {
        val tvCategoryName = view.findViewById<TextView>(R.id.tvCategoryName)
        val tvDescription = view.findViewById<TextView>(R.id.tvDescription)
        val ivIcon = view.findViewById<ImageView>(R.id.ivIcon)
        val btnCategory = view.findViewById<TextView>(R.id.btnCategory)
    }

    override fun getCount(): Int = categories.size
    override fun getItem(position: Int): Any = categories[position]
    override fun getItemId(position: Int): Long = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val holder: ViewHolder
        val view: View

        if (convertView == null) {
            view = LayoutInflater.from(context)
                .inflate(R.layout.category_item, parent, false)
            holder = ViewHolder(view)
            view.tag = holder
        } else {
            view = convertView
            holder = convertView.tag as ViewHolder
        }

        val category = categories[position]

        holder.tvCategoryName.text = category.name
        holder.tvDescription.text = category.description

        val imageRes = when (category.name.lowercase()) {
            "academic" -> R.drawable.academic
            "cultural" -> R.drawable.cultural
            "sport" -> R.drawable.sport
            else -> R.drawable.ic_launcher_background
        }
        holder.ivIcon.setImageResource(imageRes)

        val btnCategory = view.findViewById<TextView>(R.id.btnCategory)
        btnCategory.setOnClickListener {
            val intent = Intent(context, EventsActivity::class.java).apply {
                putExtra("categoryName", category.name.lowercase())
            }
            context.startActivity(intent)
        }

        return view
    }
}