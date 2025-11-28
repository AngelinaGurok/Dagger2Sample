package com.example.dagger2sample.di

import com.example.dagger2sample.MainActivity
import dagger.Component

// "the injector"
@Component (modules = [WheelsModule::class, DieselEngineModule::class])
interface CarComponent {

    fun inject(mainActivity: MainActivity)
}