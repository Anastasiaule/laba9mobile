package com.example.laba9.presentation.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.laba9.R
import com.example.laba9.domain.models.Monster

class MonsterAdapter(
    private val onItemClick: (Monster) -> Unit,
    private val onDeleteClick: (Monster, Int) -> Unit
) : RecyclerView.Adapter<MonsterAdapter.MonsterViewHolder>() {

    private var monsters = listOf<Monster>()

    fun updateData(newMonsters: List<Monster>) {
        monsters = newMonsters
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MonsterViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_monster, parent, false)
        return MonsterViewHolder(view)
    }

    override fun onBindViewHolder(holder: MonsterViewHolder, position: Int) {
        holder.bind(monsters[position], position)
    }

    override fun getItemCount(): Int = monsters.size

    inner class MonsterViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val nameTextView: TextView = itemView.findViewById(R.id.monsterName)
        private val typeTextView: TextView = itemView.findViewById(R.id.monsterType)
        private val statsTextView: TextView = itemView.findViewById(R.id.monsterStats)
        private val deleteButton: ImageButton = itemView.findViewById(R.id.deleteButton)

        fun bind(monster: Monster, position: Int) {
            nameTextView.text = monster.name
            typeTextView.text = monster.type
            statsTextView.text = "❤️ ${monster.health}  ⚔️ ${monster.damage}"

            itemView.setOnClickListener {
                onItemClick(monster)
            }

            deleteButton.setOnClickListener {
                onDeleteClick(monster, position)
            }
        }
    }
}