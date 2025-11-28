package com.example.dagger2sample.di

import com.example.dagger2sample.Car
import com.example.dagger2sample.DieselEngine
import com.example.dagger2sample.MainActivity
import dagger.Component

// "the injector"
@Component (modules = [WheelsModule::class, PetrolEngineModule::class])
interface CarComponent {

    fun inject(mainActivity: MainActivity)
}