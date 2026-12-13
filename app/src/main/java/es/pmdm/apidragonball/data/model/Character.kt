package es.pmdm.apidragonball.data.model

data class Character(
    val id: Int,
    val name: String,
    val ki: String,
    val maxKi: String,
    val race: String,
    val gender: String,
    val description: String,
    val image: String,
    val affiliation: String,
    val deletedAt: String?,
    val originPlanet: OriginPlanet?,  // ? porque puede ser nulo
    val transformations: List<Transformations>? // ? porque puede ser nulo
)
