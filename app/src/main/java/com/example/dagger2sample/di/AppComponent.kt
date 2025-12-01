package com.example.dagger2sample.di

import com.example.dagger2sample.car.Driver
import dagger.Component
import javax.inject.Singleton

@Singleton
@Component(modules = [DriverModule::class])
interface AppComponent {
    fun getActivityComponentFactory(): ActivityComponent.Factory

    @Component.Factory
    interface Factory{
        fun create(driverModule: DriverModule): AppComponent
    }
}