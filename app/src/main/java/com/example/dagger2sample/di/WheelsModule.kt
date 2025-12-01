package com.example.dagger2sample.di

import com.example.dagger2sample.car.Rims
import com.example.dagger2sample.car.Tires
import com.example.dagger2sample.car.Wheels
import dagger.Module
import dagger.Provides
import javax.inject.Singleton

@Module
class WheelsModule {
    companion object{
        @Provides
        fun provideRims(): Rims {
            return Rims()
        }

        @PerActivity
        @Provides
        fun provideTires(): Tires {
            val tires = Tires()
            tires.inflate()
            return tires
        }

        @Provides
        fun provideWheels(rims: Rims, tires: Tires): Wheels {
            return Wheels(rims, tires)
        }
    }
}