package com.bjdev.sceenly.core.di

import com.bjdev.sceenly.BuildConfig
import android.content.Context
import com.bjdev.sceenly.core.network.AuthInterceptor
import com.bjdev.sceenly.core.network.TMDBApi
import com.bjdev.sceenly.features.tmdb.data.repositories.TMDBRepositoryImpl
import com.bjdev.sceenly.features.tmdb.domain.repositories.TMDBRepository
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class AppContainer(context: Context)  {
    private val okHttpClient : OkHttpClient by lazy {
        OkHttpClient.Builder()
            .addInterceptor(AuthInterceptor())
            .build()
    }
    private val retrofit = Retrofit.Builder()
        .baseUrl(BuildConfig.BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val tMDBApi : TMDBApi by lazy {
        retrofit.create(TMDBApi::class.java)
    }

    val tmdbRepository : TMDBRepository by lazy{
        TMDBRepositoryImpl(tMDBApi)
    }

}