package es.pmdm.apidragonball.data.repository

import es.pmdm.apidragonball.data.model.CharactersResponse
import es.pmdm.apidragonball.data.remote.RetrofitInstance

class CharacterRepository {

    suspend fun getPosts(): CharactersResponse {
        return RetrofitInstance.instance.traerPersonajes()
    }
}