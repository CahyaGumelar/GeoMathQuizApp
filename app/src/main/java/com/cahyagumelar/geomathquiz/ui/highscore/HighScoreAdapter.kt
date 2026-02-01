package com.cahyagumelar.geomathquiz.ui.highscore

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.cahyagumelar.geomathquiz.R
import com.cahyagumelar.geomathquiz.data.entity.Score

class HighScoreAdapter(private var scores: List<Score>) :
    RecyclerView.Adapter<HighScoreAdapter.HighScoreViewHolder>() {

    inner class HighScoreViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvRank: TextView = view.findViewById(R.id.tvRank)
        val tvUsername: TextView = view.findViewById(R.id.tvUsername)
        val tvCategory: TextView = view.findViewById(R.id.tvCategory)
        val tvScore: TextView = view.findViewById(R.id.tvScore)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HighScoreViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_high_score, parent, false)
        return HighScoreViewHolder(view)
    }

    override fun onBindViewHolder(holder: HighScoreViewHolder, position: Int) {
        val score = scores[position]
        val context = holder.itemView.context

        // Set rank with medal for top 3
        holder.tvRank.text = when (position) {
            0 -> "🥇"
            1 -> "🥈"
            2 -> "🥉"
            else -> (position + 1).toString()
        }

        holder.tvUsername.text = score.username
        holder.tvCategory.text = if (score.category == "bangunDatar") {
            "Bangun Datar"
        } else {
            "Bangun Ruang"
        }
        holder.tvScore.text = score.score.toString()

        // Change color based on rank
        val rankColor = when (position) {
            0 -> R.drawable.bg_gradient_orange
            1 -> R.color.gray_400
            2 -> R.color.orange_400
            else -> R.drawable.bg_gradient_blue
        }
        holder.tvRank.setBackgroundResource(rankColor)
    }

    override fun getItemCount() = scores.size

    fun updateScores(newScores: List<Score>) {
        scores = newScores
        notifyDataSetChanged()
    }
}