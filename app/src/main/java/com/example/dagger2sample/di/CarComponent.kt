package com.example.dagger2sample.di

import com.example.dagger2sample.MainActivity
import com.example.dagger2sample.car.DieselEngine
import dagger.BindsInstance
import dagger.Component
import javax.inject.Named

// "the injector"
@Component (modules = [WheelsModule::class, PetrolEngineModule::class])
interface CarComponent {
    fun inject(mainActivity: MainActivity)

    @Component.Builder
    interface Builder{
        @BindsInstance
        fun horsePower(@Named("horse power") horsePower: Int) : Builder

        @BindsInstance
        fun engineCapacity(@Named("engine capacity") engineCapacity: Int) : Builder

        fun build(): CarComponent
    }
}