package com.example.dagger2sample.di

import com.example.dagger2sample.car.Driver
import dagger.Module
import dagger.Provides
import javax.inject.Singleton

@Module
class DriverModule(private var driverName: String) {


    @Provides
    @Singleton
    fun provideDriver(): Driver {
        return Driver(driverName)
    }


}