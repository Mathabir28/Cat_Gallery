package com.example.cat_gallery.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cat_gallery.data.Breed
import com.example.cat_gallery.data.CatApiService
import com.example.cat_gallery.data.CatRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class CatViewModel : ViewModel() {
    private val repository = CatRepository(CatApiService.create())

    private val _breeds = MutableStateFlow<List<Breed>>(emptyList())
    val breeds: StateFlow<List<Breed>> = _breeds
    
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    val filteredBreeds: StateFlow<List<Breed>> = combine(_breeds, _searchQuery) { breeds, query ->
        if (query.isEmpty()) {
            breeds
        } else {
            breeds.filter { 
                it.name.contains(query, ignoreCase = true) || 
                it.origin?.contains(query, ignoreCase = true) == true 
            }
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    init {
        fetchBreeds()
    }

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
    }

    fun fetchBreeds() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                _breeds.value = repository.getBreeds()
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                _isLoading.value = false
            }
        }
    }
}
