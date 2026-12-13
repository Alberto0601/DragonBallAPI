package es.pmdm.apidragonball.data.remote

import es.pmdm.apidragonball.data.model.CharactersResponse
import retrofit2.http.GET

interface DragonBallApi {

    //aquí es donde pido los personajes

    @GET("characters")
    suspend fun traerPersonajes(): CharactersResponse

    //suspend es para que sea asincrona
}
