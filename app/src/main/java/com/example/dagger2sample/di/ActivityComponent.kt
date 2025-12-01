package com.example.dagger2sample.di

import com.example.dagger2sample.MainActivity
import com.example.dagger2sample.car.Car
import dagger.BindsInstance
import dagger.Component
import dagger.Subcomponent
import javax.inject.Named

// "the injector"
@PerActivity //because Driver is a singleton
@Subcomponent (modules = [WheelsModule::class, PetrolEngineModule::class])
interface ActivityComponent {
    fun inject(mainActivity: MainActivity)

    fun getCar(): Car

    @Subcomponent.Factory
    interface Factory{
        fun create(
            @BindsInstance @Named("horse power") horsePower: Int,
            @BindsInstance @Named("engine capacity") engineCapacity: Int
        ) : ActivityComponent
    }
}