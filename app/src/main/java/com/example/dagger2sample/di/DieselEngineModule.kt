package com.example.dagger2sample.di

import com.example.dagger2sample.DieselEngine
import com.example.dagger2sample.Engine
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
abstract class DieselEngineModule{

    @Binds
    abstract fun bindDieselEngine(dieselEngine: DieselEngine) : Engine
}
