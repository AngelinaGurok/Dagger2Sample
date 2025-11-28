package com.example.dagger2sample.di

import com.example.dagger2sample.Rims
import com.example.dagger2sample.Tires
import com.example.dagger2sample.Wheels
import dagger.Module
import dagger.Provides

@Module
class WheelsModule {
    companion object{
        @Provides
        fun provideRims(): Rims{
            return Rims()
        }

        @Provides
        fun provideTires(): Tires{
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