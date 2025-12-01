package com.example.dagger2sample.di

import com.example.dagger2sample.car.Driver
import dagger.Module
import dagger.Provides
import javax.inject.Singleton

@Module
abstract class DriverModule {

    companion object{
        @Provides
        @Singleton
        fun provideDriver(): Driver {
            return Driver()
        }
    }

}