package com.example.trix.adapter

import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.trix.databinding.ItemNewsBinding
import com.example.trix.models.Article

class TrixAdapter(
    private val articles: List<Article>
) : RecyclerView.Adapter<TrixAdapter.NewsViewHolder>() {

    inner class NewsViewHolder(
        val binding: ItemNewsBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): NewsViewHolder {

        val binding = ItemNewsBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return NewsViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: NewsViewHolder,
        position: Int
    ) {

        val article = articles[position]

        holder.binding.textTitle.text =
            article.title

        holder.binding.textDescription.text =
            article.description ?: "No description"

        Glide.with(holder.itemView.context)
            .load(article.image)
            .placeholder(android.R.drawable.ic_menu_report_image)
            .into(holder.binding.imageNews)

        holder.itemView.setOnClickListener {

            val intent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse(article.url)
            )

            holder.itemView.context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int {
        return articles.size
    }
}