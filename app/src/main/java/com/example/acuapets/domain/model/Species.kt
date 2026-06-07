package com.example.acuapets.domain.model

enum class SpeciesType {
    FISH, PLANT, INVERTEBRATE, DECORATION
}

data class Species(
    val id: String,
    val name: String,
    val type: SpeciesType,
    val imageUrl: String? = null
)
