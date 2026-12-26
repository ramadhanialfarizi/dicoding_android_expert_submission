package com.example.core.network

import com.example.core.BuildConfig
import com.squareup.moshi.Moshi
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import okhttp3.CertificatePinner

object NetworkModule {
    private val moshi = Moshi.Builder()
        .add(KotlinJsonAdapterFactory())
        .build()

    private val logging = HttpLoggingInterceptor { message ->
        val prefix = when {
            message.startsWith("-->") -> "REQUEST"
            message.startsWith("<--") -> "RESPONSE"
            message.contains(":") -> "HEADER"
            else -> "LOG"
        }
        android.util.Log.d("NetworkModule", "$prefix: $message")
    }.apply {
        level = if (BuildConfig.DEBUG) {
            HttpLoggingInterceptor.Level.BODY
        } else {
            HttpLoggingInterceptor.Level.NONE
        }
    }

    private val headerInterceptor = Interceptor { chain ->
        val request = chain.request()
            .newBuilder()
            .addHeader("Content-Type", "application/json")
            .addHeader("Accept", "application/json")
            .build()

        chain.proceed(request)
    }

    private const val HOST_NAME = BuildConfig.HOST_NAME

    private val certificatePinner = CertificatePinner.Builder()
        .add(HOST_NAME, "sha256/+r8a2Dx/46RTDbMG8eIUmDfLEkW5wt1ns+pavC2QrG8=") // Primary Certificate Hash
        .add(HOST_NAME, "sha256/CNW8OS6mTN4VendQ1LHf2BLf1HdcLyIkUIU9eQb51II=") // Intermediate CA Hash / Backup
        .add(HOST_NAME, "sha256/9+ze1cZgR9KO1kZrVDxA4HQ6voHRCSVNz4RdTCx4U8U=") // Root CA Hash / Backup
        .build()


    private val client =
        OkHttpClient.Builder()
            .addInterceptor(headerInterceptor)
            .addInterceptor(logging)
            .certificatePinner(certificatePinner)
            .build()

    val api: Retrofit =
        Retrofit.Builder()
            .baseUrl(BuildConfig.BASE_URL)
            .client(client)
            .addConverterFactory(
                MoshiConverterFactory.create(moshi)
            )
            .build()
}