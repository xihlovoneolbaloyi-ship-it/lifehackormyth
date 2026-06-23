package com.ST10536956.lifehackapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ReviewAdapter(private val questions: List<Question>) :
    RecyclerView.Adapter<ReviewAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val questionText: TextView = view.findViewById(R.id.questionText)
        val answerText: TextView = view.findViewById(R.id.answerText)
        val explanationText: TextView = view.findViewById(R.id.explanationText)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): View {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_review, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val q = questions[position]
        holder.questionText.text = q.text
        holder.answerText.text = if (q.isHack) "Hack" else "Myth"
        holder.explanationText.text = q.explanation
    }

    override fun getItemCount(): Int = questions.size
}