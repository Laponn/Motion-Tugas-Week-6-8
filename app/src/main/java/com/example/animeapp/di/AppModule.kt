package com.example.animeapp.di

import android.content.Context
import androidx.room.Room
import com.example.animeapp.data.local.AppDatabase
import com.example.animeapp.data.local.FavoriteAnimeDao
import com.example.animeapp.data.remote.retrofit.JikanApi
import com.example.animeapp.data.repository.AnimeRepository
import com.example.animeapp.data.repository.AnimeRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides @Singleton
    fun provideOkHttp(): OkHttpClient {
        val logger = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
        return OkHttpClient.Builder()
            .addInterceptor(logger)
            .build()
    }

    @Provides @Singleton
    fun provideRetrofit(client: OkHttpClient): Retrofit =
        Retrofit.Builder()
            .baseUrl("https://api.jikan.moe/")
            .client(client)
            .addConverterFactory(GsonConverterFactory.create()) // ✅ FIX UTAMA
            .build()

    @Provides @Singleton
    fun provideApi(retrofit: Retrofit): JikanApi =
        retrofit.create(JikanApi::class.java)

    @Provides @Singleton
    fun provideDb(@ApplicationContext ctx: Context): AppDatabase =
        Room.databaseBuilder(ctx, AppDatabase::class.java, "anime.db").build()

    @Provides
    fun provideDao(db: AppDatabase): FavoriteAnimeDao = db.favoriteDao()

    @Provides @Singleton
    fun provideRepo(api: JikanApi, dao: FavoriteAnimeDao): AnimeRepository =
        AnimeRepositoryImpl(api, dao)
}
