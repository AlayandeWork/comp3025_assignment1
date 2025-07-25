package ca.georgiancollege.assignment1

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import ca.georgiancollege.assignment1.databinding.MovieItemDetailBinding
import com.bumptech.glide.Glide

class MovieAdapter(
   private var movieList: List<Movie>,
   private val onItemClick: (Movie) -> Unit
) : RecyclerView.Adapter<MovieAdapter.MovieViewHolder>() {

   inner class MovieViewHolder(val binding: MovieItemDetailBinding) :
      RecyclerView.ViewHolder(binding.root)

   override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MovieViewHolder {
      val binding = MovieItemDetailBinding.inflate(LayoutInflater.from(parent.context), parent, false)
      return MovieViewHolder(binding)
   }

   @SuppressLint("SetTextI18n")
   override fun onBindViewHolder(holder: MovieViewHolder, position: Int) {
      val movie = movieList[position]
      with(holder.binding) {
         textTitle.text = movie.title
         textYear.text = "Year: ${movie.year}"
         textRating.text = "Rating: ${movie.rating}"
         textDirector.text = "Director: ${movie.director}"

         Glide.with(imagePoster.context)
            .load(movie.posterUrl)
            .placeholder(R.drawable.placeholder)
            .error(R.drawable.placeholder)
            .into(imagePoster)

         root.setOnClickListener {
            onItemClick(movie)
         }
      }
   }

   override fun getItemCount(): Int = movieList.size

   fun updateList(newList: List<Movie>) {
      movieList = newList
      notifyDataSetChanged()
   }
}
