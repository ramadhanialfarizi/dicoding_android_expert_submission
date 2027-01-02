package com.example.firstsubmissionexpert.presentation.home.view.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.firstsubmissionexpert.databinding.ItemEventBinding
import com.example.firstsubmissionexpert.domain.entity.list.EventDataEntity

class EventAdapter : ListAdapter<EventDataEntity, EventAdapter.EventViewHolder>(DIFF_CALLBACK) {

    var onItemClick: ((EventDataEntity) -> Unit)? = null

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EventViewHolder {
        val binding = ItemEventBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return EventViewHolder(binding)
    }

    override fun onBindViewHolder(holder: EventViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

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

    companion object {
        private val DIFF_CALLBACK = object : DiffUtil.ItemCallback<EventDataEntity>() {
            override fun areItemsTheSame(oldItem: EventDataEntity, newItem: EventDataEntity): Boolean =
                oldItem.id == newItem.id

            override fun areContentsTheSame(oldItem: EventDataEntity, newItem: EventDataEntity): Boolean =
                oldItem == newItem
        }
    }
}
