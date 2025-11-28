package com.example.dagger2sample.di

import com.example.dagger2sample.car.Engine
import com.example.dagger2sample.car.PetrolEngine
import dagger.Binds
import dagger.Module

@Module
abstract class PetrolEngineModule {
    @Binds
    abstract fun bindPetrolEngine(petrolEngine: PetrolEngine): Engine
}