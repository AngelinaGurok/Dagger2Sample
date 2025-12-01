package com.example.dagger2sample

import android.app.Application
import com.example.dagger2sample.di.ActivityComponent
import com.example.dagger2sample.di.AppComponent
import com.example.dagger2sample.di.DaggerAppComponent
import com.example.dagger2sample.di.DriverModule

class App : Application() {
    private lateinit var component: AppComponent
    override fun onCreate() {
        super.onCreate()
        component = DaggerAppComponent.factory().create(DriverModule("Hans"))
    }
    fun getComponent(): AppComponent{
        return component
    }
}