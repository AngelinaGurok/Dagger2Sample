package com.example.dagger2sample

import android.app.Application
import com.example.dagger2sample.di.ActivityComponent
import com.example.dagger2sample.di.AppComponent
import com.example.dagger2sample.di.DaggerAppComponent

class App : Application() {
    private lateinit var component: AppComponent
    override fun onCreate() {
        super.onCreate()
        component = DaggerAppComponent.create()
    }
    fun getComponent(): AppComponent{
        return component
    }
}