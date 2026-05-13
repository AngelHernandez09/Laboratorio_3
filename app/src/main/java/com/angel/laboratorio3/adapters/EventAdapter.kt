package com.angel.laboratorio3.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView
import com.angel.laboratorio3.R
import com.angel.laboratorio3.dataClasses.Events

class EventAdapter(
    private val context: Context,
    private val events: List<Events>
): BaseAdapter() {
    private class ViewHolder(view: View){
        val tvEventName = view.findViewById<TextView>(R.id.tvEventName)
        val tvEventDate = view.findViewById<TextView>(R.id.tvEventDate)
        val tvEventTime = view.findViewById<TextView>(R.id.tvEventTime)
    }

    override fun getCount(): Int = events.size
    override fun getItem(position: Int): Any = events[position]
    override fun getItemId(position: Int): Long = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val holder: ViewHolder
        val view: View

        if (convertView == null) {
            view = LayoutInflater.from(context)
                .inflate(R.layout.event_item, parent, false)
            holder = ViewHolder(view)
            view.tag = holder
        }else{
            view = convertView
            holder = convertView.tag as ViewHolder
        }

        val event = events[position]

        holder.tvEventName.text = event.name
        holder.tvEventDate.text = event.date
        holder.tvEventTime.text = event.time

        return view
    }
}