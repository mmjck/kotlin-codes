package com.mmjck.picpay

import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import okhttp3.OkHttpClient
import retrofit2.Call
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var progressBar: ProgressBar
    private lateinit var adapter: UserListAdapter

    private val gson: Gson by lazy {
        GsonBuilder().create()
    }

    private val url = "https://609a908e0f5a13001721b74e.mockapi.io/picpay/api/"

    private val okHttp: OkHttpClient  by lazy {
        OkHttpClient.Builder().build()
    }

    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(url)
            .client(okHttp)
            .addConverterFactory(GsonConverterFactory.create(gson))
            .build()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        configure()
    }



    private val service: PicPayService by lazy {
        retrofit.create(PicPayService::class.java)
    }

    private fun configure(){
        progressBar = findViewById(R.id.activity_main_progress_bar)
        adapter = UserListAdapter()
        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(this)



        progressBar.visibility = View.VISIBLE

        service.getUsers()
            .enqueue(object : retrofit2.Callback<List<User>> {
                override fun onFailure(call : Call<List<User>>, t: Throwable ){
                    val message = "Something is wrong"

                    progressBar.visibility = View.GONE
                    recyclerView.visibility = View.GONE

                    Toast.makeText(this@MainActivity, message, Toast.LENGTH_SHORT).show()
                }


                override fun onResponse(call : Call<List<User>>, response: Response<List<User>>){
                    progressBar.visibility = View.GONE
                    adapter.users = response.body()!!
                }
            })
    }

}