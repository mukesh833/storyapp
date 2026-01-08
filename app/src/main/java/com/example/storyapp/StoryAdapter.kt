package com.example.storyapp

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

//import com.bumptech.glide.Glide

class StoryAdapter(private val context: Context, private val storyList: MutableList<Booksname>) : RecyclerView.Adapter<StoryAdapter.viewholder>() {

     class viewholder(itemView: View) :RecyclerView.ViewHolder(itemView) {
 var text:TextView = itemView.findViewById(R.id.bookname)
         var image:ImageView = itemView.findViewById(R.id.image)
         var card:CardView = itemView.findViewById(R.id.card)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StoryAdapter.viewholder {
        var v:View=LayoutInflater.from(context).inflate((R.layout.activity_item),parent,false)
        return viewholder(v)
    }

    override fun onBindViewHolder(holder: StoryAdapter.viewholder, position: Int) {
        holder.text.text=storyList.get(position).book_name



        val url:String=storyList.get(position).book_image_link!!

        Glide
            .with(context)
            .load(storyList.get(position).book_image_link)
            .centerCrop()
           .into(holder.image)




        holder.card.setOnClickListener {
            val book = storyList.get(position)
            if (book.link != null && book.link!!.isNotEmpty()) {
                val intent = Intent(context, PdfViewerActivity::class.java)
                intent.putExtra("pdf_url", book.link)
                context.startActivity(intent)
            } else {
                 android.widget.Toast.makeText(context, "No PDF link available", android.widget.Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun getItemCount(): Int {
        return storyList.size
    }



}