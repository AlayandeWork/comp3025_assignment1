package ca.georgiancollege.assignment1

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import ca.georgiancollege.assignment1.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

   private lateinit var binding: ActivityMainBinding
   private val viewModel: MainViewModel by viewModels()
   private lateinit var adapter: MovieAdapter

   override fun onCreate(savedInstanceState: Bundle?) {
      super.onCreate(savedInstanceState)
      binding = ActivityMainBinding.inflate(layoutInflater)
      setContentView(binding.root)

      // Set up adapter
      adapter = MovieAdapter(emptyList()) { movie ->
         val intent = Intent(this, MovieDetailActivity::class.java)
         intent.putExtra("imdbID", movie.imdbID)
         startActivity(intent)
      }

      binding.recyclerView.layoutManager = LinearLayoutManager(this)
      binding.recyclerView.adapter = adapter

      // Search button
      binding.buttonSearch.setOnClickListener {
         val query = binding.editSearch.text.toString().trim()
         if (query.isNotEmpty()) {
            viewModel.search(query)

            // Show RecyclerView & clear button
            binding.recyclerView.visibility = View.VISIBLE
            binding.buttonClear.visibility = View.VISIBLE
            binding.textNoResults.visibility = View.GONE

            // Animate search bar up
            binding.editSearch.animate().translationY(-300f).setDuration(300).start()
            binding.buttonSearch.animate().translationY(-300f).setDuration(300).start()
         } else {
            Toast.makeText(this, "Enter a search term", Toast.LENGTH_SHORT).show()
         }
      }

      // Clear button
      binding.buttonClear.setOnClickListener {
         binding.editSearch.setText("")
         adapter.updateList(emptyList())
         binding.recyclerView.visibility = View.GONE
         binding.buttonClear.visibility = View.GONE
         binding.textNoResults.visibility = View.GONE

         // Reset animation
         binding.editSearch.animate().translationY(0f).setDuration(300).start()
         binding.buttonSearch.animate().translationY(0f).setDuration(300).start()
      }

      // Observe search results
      viewModel.movies.observe(this) { movies ->
         adapter.updateList(movies)
         if (movies.isEmpty()) {
            binding.recyclerView.visibility = View.GONE
            binding.textNoResults.visibility = View.VISIBLE
         } else {
            binding.recyclerView.visibility = View.VISIBLE
            binding.textNoResults.visibility = View.GONE
         }
      }
   }
}
