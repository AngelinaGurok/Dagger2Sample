package com.example.dagger2sample.di

import com.example.dagger2sample.MainActivity
import com.example.dagger2sample.car.Car
import com.example.dagger2sample.car.DieselEngine
import dagger.BindsInstance
import dagger.Component
import javax.inject.Named
import javax.inject.Singleton

// "the injector"
@Singleton //because Driver is a singleton
@Component (modules = [WheelsModule::class, PetrolEngineModule::class])
interface CarComponent {
    fun inject(mainActivity: MainActivity)

    fun getCar(): Car

    //created interface Builder where we define methods which should be
    //available - we created build method which returns CarComponent
    //and added horsePower and engineCapacity which return Builder
    //so we can call them one after another. !!!And PetrolEngineModule is still abstract
    @Component.Builder
    interface Builder{
        @BindsInstance
        fun horsePower(@Named("horse power") horsePower: Int) : Builder

        @BindsInstance
        fun engineCapacity(@Named("engine capacity") engineCapacity: Int) : Builder

        fun build(): CarComponent
    }
}