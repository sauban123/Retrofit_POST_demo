package com.example.retrofitdemo

import android.os.Bundle
import android.util.Log
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.LiveData
import androidx.lifecycle.liveData
import retrofit2.Response

class MainActivity : AppCompatActivity() {
    private lateinit var textView: TextView
    private lateinit var retService :AlbumService

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        retService = RetrofitInstance.getRetrofitInstance().create(AlbumService::class.java)

        textView = findViewById(R.id.textView) // Initialize textView correctly
        uploadAlbum()
    }

    private fun uploadAlbum() {
        val album = AlbumsItem(1, "Sauban", 5)
        val postResponse: LiveData<Response<AlbumsItem>> = liveData {
            val response = retService.uploadAlbum(album)
            emit(response)
        }

        postResponse.observe(this) { response ->
            if (response.isSuccessful) {
                val receivedAlbumsItem = response.body()
                val result = """
                    Album title: ${receivedAlbumsItem?.title}
                    Album id: ${receivedAlbumsItem?.id}
                    Album userId: ${receivedAlbumsItem?.userId}
                """.trimIndent()

                textView.text = result
            } else {
                Log.e("API_ERROR", "Failed to fetch data: ${response.errorBody()?.string()}")
            }
        }
    }
}
