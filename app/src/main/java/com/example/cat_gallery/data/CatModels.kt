package com.example.cat_gallery.data

import com.google.gson.annotations.SerializedName

data class Breed(
    val id: String,
    val name: String,
    val origin: String? = "Unknown",
    val temperament: String? = "Unknown",
    @SerializedName("life_span")
    val lifeSpan: String? = "Unknown",
    val description: String? = "",
    @SerializedName("reference_image_id")
    val referenceImageId: String? = null,
    val image: BreedImage? = null
) {
    val imageUrl: String?
        get() {
            // 1. Gunakan URL dari objek image jika ada
            if (image?.url != null) return image.url
            
            // 2. Jika tidak ada, coba buat URL manual dari reference_image_id
            // Kebanyakan gambar di API ini adalah .jpg
            return referenceImageId?.let { "https://cdn2.thecatapi.com/images/$it.jpg" }
        }
}

data class BreedImage(
    val url: String?
)
