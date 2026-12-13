package es.pmdm.apidragonball.data.model

// Respuesta paginada de /api/characters
data class CharactersResponse(
    val items: List<Character>,
    val meta: Meta,
    val links: Links
)




