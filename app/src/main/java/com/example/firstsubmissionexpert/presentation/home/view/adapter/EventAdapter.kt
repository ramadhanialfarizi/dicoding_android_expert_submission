package com.example.firstsubmissionexpert.presentation.home.view.adapter

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.firstsubmissionexpert.databinding.ItemEventBinding
import com.example.firstsubmissionexpert.domain.entity.list.EventDataEntity

class EventAdapter : RecyclerView.Adapter<EventAdapter.EventViewHolder>() {

    private val eventList = mutableListOf<EventDataEntity>()
    var onItemClick: ((EventDataEntity) -> Unit)? = null

    @SuppressLint("NotifyDataSetChanged")
    fun submitList(list: List<EventDataEntity>) {
        eventList.clear()
        eventList.addAll(list)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EventViewHolder {
        val binding = ItemEventBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return EventViewHolder(binding)
    }

    override fun onBindViewHolder(holder: EventViewHolder, position: Int) {
        holder.bind(eventList[position])
    }

    override fun getItemCount(): Int = eventList.size

    inner class EventViewHolder(private val binding: ItemEventBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(event: EventDataEntity) {
            binding.apply {
                tvEventName.text = event.name
                tvEventSummary.text = event.summary

                Glide.with(itemView.context)
                    .load(event.imageLogo)
                    .into(ivEventLogo)

                root.setOnClickListener {
                    onItemClick?.invoke(event)
                }
            }
        }
    }
}