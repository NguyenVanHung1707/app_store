package com.example.app_store.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.app_store.R
import com.example.app_store.model.AppItem

class HorizontalAppAdapter(private val items: List<AppItem>) :
    RecyclerView.Adapter<HorizontalAppAdapter.AppViewHolder>() {

    class AppViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val icon: ImageView = itemView.findViewById(R.id.iconImageView)
        val name: TextView = itemView.findViewById(R.id.nameTextView)
        val rating: TextView = itemView.findViewById(R.id.ratingTextView)
        val size: TextView = itemView.findViewById(R.id.sizeTextView)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AppViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_app, parent, false)
        return AppViewHolder(view)
    }

    override fun onBindViewHolder(holder: AppViewHolder, position: Int) {
        val item = items[position]
        if (item.imageUrl != null) {
            holder.icon.load(item.imageUrl) {
                crossfade(true)
                placeholder(R.mipmap.ic_launcher)
                error(R.mipmap.ic_launcher)
            }
        } else if (item.iconRes != 0) {
            holder.icon.setImageResource(item.iconRes)
        } else {
            holder.icon.setImageResource(R.mipmap.ic_launcher)
        }
        holder.name.text = item.name
        holder.rating.text = String.format("%.1f★", item.rating)
        holder.size.text = "${item.sizeMb} MB"
    }

    override fun getItemCount(): Int = items.size
}
