package com.example.laba9.presentation.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.laba9.R
import com.example.laba9.domain.models.Participant

class ParticipantAdapter(
    private val onItemClick: (Participant) -> Unit,
    private val onDeleteClick: (Participant, Int) -> Unit
) : RecyclerView.Adapter<ParticipantAdapter.ParticipantViewHolder>() {

    private var participants = listOf<Participant>()

    fun updateData(newParticipants: List<Participant>) {
        participants = newParticipants
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ParticipantViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_participant, parent, false)
        return ParticipantViewHolder(view)
    }

    override fun onBindViewHolder(holder: ParticipantViewHolder, position: Int) {
        holder.bind(participants[position], position)
    }

    override fun getItemCount(): Int = participants.size

    inner class ParticipantViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val nameTextView: TextView = itemView.findViewById(R.id.participantName)
        private val deleteButton: ImageButton = itemView.findViewById(R.id.deleteButton)

        fun bind(participant: Participant, position: Int) {
            nameTextView.text = participant.getDisplayName()

            itemView.setOnClickListener {
                onItemClick(participant)
            }

            deleteButton.setOnClickListener {
                onDeleteClick(participant, position)
            }
        }
    }
}