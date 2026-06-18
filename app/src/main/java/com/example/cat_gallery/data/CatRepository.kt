package com.example.cat_gallery.data

class CatRepository(private val apiService: CatApiService) {
    suspend fun getBreeds(): List<Breed> {
        return apiService.getBreeds()
    }
}
