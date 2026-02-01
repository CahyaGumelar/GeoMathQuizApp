package com.cahyagumelar.geomathquiz.ui.materi

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.cahyagumelar.geomathquiz.R
import com.cahyagumelar.geomathquiz.data.entity.MateriItem

class MateriAdapter(private val items: List<MateriItem>) :
    RecyclerView.Adapter<MateriAdapter.MateriViewHolder>() {

    inner class MateriViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvIcon: TextView = view.findViewById(R.id.tvIcon)
        val tvName: TextView = view.findViewById(R.id.tvName)
        val tvNameEnglish: TextView = view.findViewById(R.id.tvNameEnglish)
        val formulasContainer: ViewGroup = view.findViewById(R.id.formulasContainer)
        val noteCard: CardView = view.findViewById(R.id.noteCard)
        val tvNote: TextView = view.findViewById(R.id.tvNote)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MateriViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_materi, parent, false)
        return MateriViewHolder(view)
    }

    override fun onBindViewHolder(holder: MateriViewHolder, position: Int) {
        val item = items[position]

        holder.tvIcon.text = item.icon
        holder.tvName.text = item.name
        holder.tvNameEnglish.text = item.nameEnglish

        // Clear previous formulas
        holder.formulasContainer.removeAllViews()

        // Add formulas
        val context = holder.itemView.context

        item.keliling?.let {
            addFormula(holder.formulasContainer, "Keliling:", it)
        }

        item.luas?.let {
            addFormula(holder.formulasContainer, "Luas:", it)
        }

        item.volume?.let {
            addFormula(holder.formulasContainer, "Volume:", it)
        }

        item.luasPermukaan?.let {
            addFormula(holder.formulasContainer, "Luas Permukaan:", it)
        }

        // Show note if exists
        if (item.note != null) {
            holder.noteCard.visibility = View.VISIBLE
            holder.tvNote.text = item.note
        } else {
            holder.noteCard.visibility = View.GONE
        }
    }

    private fun addFormula(container: ViewGroup, label: String, formula: String) {
        val context = container.context
        val formulaCard = LayoutInflater.from(context)
            .inflate(R.layout.item_formula, container, false)

        formulaCard.findViewById<TextView>(R.id.tvFormulaLabel).text = label
        formulaCard.findViewById<TextView>(R.id.tvFormula).text = formula

        container.addView(formulaCard)
    }

    override fun getItemCount() = items.size
}