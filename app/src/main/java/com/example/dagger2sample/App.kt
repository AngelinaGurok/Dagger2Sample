package com.example.dagger2sample

import android.app.Application
import com.example.dagger2sample.di.CarComponent
import com.example.dagger2sample.di.DaggerCarComponent

class App : Application() {
    private lateinit var component: CarComponent
    override fun onCreate() {
        super.onCreate()
        component = DaggerCarComponent.builder()
            .horsePower(120)
            .engineCapacity(1000)
            .build()
    }
    fun getComponent(): CarComponent{
        return component
    }
}