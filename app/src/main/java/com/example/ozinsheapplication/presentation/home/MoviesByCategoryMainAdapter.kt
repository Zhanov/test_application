package com.example.ozinsheapplication.presentation.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.AsyncListDiffer
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.ozinsheapplication.data.model.byCategory.Movy
import com.example.ozinsheapplication.data.model.homeFrag.MainMoviesResponseItem
import com.example.ozinsheapplication.databinding.ItemCategoryMovieBinding
import com.example.ozinsheapplication.databinding.ItemMainMoviesBinding

class MoviesByCategoryMainAdapter : RecyclerView.Adapter< MoviesByCategoryMainAdapter.MoviesByCategoryMainAHolder>() {
        private val diffCallback = object : DiffUtil.ItemCallback<Movy>() {
            override fun areItemsTheSame(
                oldItem: Movy,
                newItem: Movy
            ): Boolean {

                return oldItem == newItem
            }

            override fun areContentsTheSame(
                oldItem: Movy,
                newItem: Movy
            ): Boolean {

                return oldItem == newItem
            }
        }

        private val differ = AsyncListDiffer(this, diffCallback)
        fun submitList(listMoviesMain: List<Movy>) {
            differ.submitList(listMoviesMain)
        }

        private var listenerClickAtItem: RcViewItemClickMainMoviesCallback? = null
        fun setOnMovieClickListener(listener: RcViewItemClickMainMoviesCallback) {
            this.listenerClickAtItem = listener
        }

        inner class MoviesByCategoryMainAHolder(private var binding: ItemCategoryMovieBinding): RecyclerView.ViewHolder(binding.root) {
            fun bindItem(moviesItem: Movy) {
                Glide.with(itemView.context)
                    .load(moviesItem.poster.link)
                    .into(binding.imgCategoryMovie)

                binding.tvTittleFilm.text = moviesItem.name
                binding.tvDescriptonFilm.text = moviesItem.description
                itemView.setOnClickListener{
                    listenerClickAtItem?.onclick(moviesItem.id)
                }
            }
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MoviesByCategoryMainAHolder {
            return MoviesByCategoryMainAHolder(
                ItemCategoryMovieBinding.inflate(
                    LayoutInflater.from(parent.context),
                    parent,
                    false
                )
            )
        }

        override fun getItemCount(): Int {
            return differ.currentList.size
        }

        override fun onBindViewHolder(holder: MoviesByCategoryMainAHolder, position: Int) {
            holder.bindItem(differ.currentList[position])
        }
    }