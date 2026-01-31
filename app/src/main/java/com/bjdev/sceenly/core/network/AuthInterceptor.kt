package com.bjdev.sceenly.core.network

import com.bjdev.sceenly.BuildConfig
import okhttp3.Interceptor
import okhttp3.Response

class AuthInterceptor: Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {

        val request = chain.request()
            .newBuilder()
            .addHeader(
                "Authorization",
                "Bearer ${BuildConfig.TMDB_TOKEN}"
            )
            .addHeader("accept", "application/json")
            .build()

        return chain.proceed(request)
    }
}