package es.pmdm.apidragonball.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {

    private const val URL="https://dragonball-api.com/api/" //base URL //habia un error, habia que quitar el www. de la base URL

    val instance : DragonBallApi by lazy{
        Retrofit.Builder()
            .baseUrl(URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(DragonBallApi::class.java)
    }
}