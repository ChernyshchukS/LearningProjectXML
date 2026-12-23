package pp.chsv.learningprojectxml

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path


interface PlaceholderService {
    @GET("posts/{post}")
    suspend fun getPostByID(@Path("post") postID: String): PostedMessage
}

var retrofit = Retrofit.Builder()
    .baseUrl("https://jsonplaceholder.typicode.com/")
    .addConverterFactory(GsonConverterFactory.create())
    .build()

var placeholderService = retrofit.create(PlaceholderService::class.java)