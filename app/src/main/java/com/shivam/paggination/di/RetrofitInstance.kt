package com.shivam.paggination.di

import com.shivam.paggination.network.ApiServices
import com.shivam.paggination.util.Constant
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
class RetrofitInstance {

    @Provides
    @Singleton
    fun getApiServices(): ApiServices {
        return Retrofit.Builder().baseUrl(Constant.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create()).build().create(ApiServices::class.java)
    }

}