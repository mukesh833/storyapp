package com.example.storyapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Spinner
import androidx.appcompat.widget.SearchView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class SearchFragment : Fragment() {

    private lateinit var searchView: SearchView
    private lateinit var recyclerView: RecyclerView
    private lateinit var categorySpinner: Spinner
    private lateinit var adapter: StoryAdapter // Replace with your RecyclerView Adapter
    private val categories = arrayOf("Fiction", "Non-fiction", "Science", "History") // Replace with your categories

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_search, container, false)

        // Initialize views
        searchView = view.findViewById(R.id.searchView)
        recyclerView = view.findViewById(R.id.recyclerView)
        categorySpinner = view.findViewById(R.id.categorySpinner)

        // Set up RecyclerView
      //  recyclerView.layoutManager =GridLayoutManager(this,recyclerView)


        // Set up Spinner for categories
        val spinnerAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, categories)
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        categorySpinner.adapter = spinnerAdapter
        categorySpinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                val selectedCategory = categories[position]
                performSearch(selectedCategory)
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
                // Handle nothing selected if needed
            }
        }

        // Set up SearchView
        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                performSearch(categorySpinner.selectedItem.toString(), query)
                return true
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                performSearch(categorySpinner.selectedItem.toString(), newText)
                return true
            }
        })

        return view
    }

    private fun performSearch(category: String, query: String? = null) {
        // Implement your search logic here
        // For demo, we'll just filter a list of items based on category and query
        val filteredList = mutableListOf<String>() // Replace with your data model type
        // Perform filtering based on category and query and update RecyclerView

    }
}
