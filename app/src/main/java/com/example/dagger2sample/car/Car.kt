package com.example.dagger2sample.car

import android.util.Log
import com.example.dagger2sample.di.PerActivity
import javax.inject.Inject

@PerActivity
class Car @Inject constructor(newWheels: Wheels, private var driver: Driver){

    companion object{
        private const val TAG= "Car"
    }

    @Inject public lateinit var engine: Engine
    private var wheels = newWheels

    @Inject
    public fun enableRemote(remote: Remote){
        remote.setListener(this)
    }

    public fun drive(){
        engine.start()
        Log.d(TAG, "$driver ${driver.name} drives car $this")
    }
}