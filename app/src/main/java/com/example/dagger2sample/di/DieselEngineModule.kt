package com.example.dagger2sample.di

import com.example.dagger2sample.car.DieselEngine
import com.example.dagger2sample.car.Engine
import dagger.Binds
import dagger.Module
import dagger.Provides


//We can use this method of DI, but we can make it much shorter
/*
@Module
class DieselEngineModule {

//    @Provides //DieselEngine's constructor is annotated with @Inject so we can
//    //pass parameter dieselEngine to the function provideEngine and dagger will create this object
//    fun provideDieselEngine(dieselEngine: DieselEngine) : Engine{
//        return dieselEngine
//    }
}*/
@Module
class DieselEngineModule(private var horsePower: Int){

    @Provides
    fun provideHorsePower(): Int{
        return horsePower
    }

    @Provides
    fun provideDieselEngine() : Engine{
        return DieselEngine(horsePower)
    }
}
