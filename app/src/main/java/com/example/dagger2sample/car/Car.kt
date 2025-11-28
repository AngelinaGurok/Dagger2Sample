package com.example.dagger2sample.car

import android.util.Log
import javax.inject.Inject

class Car @Inject constructor( _wheels: Wheels){

    companion object{
        private const val TAG= "Car"
    }

    @Inject public lateinit var engine: Engine
    private var wheels = _wheels

    @Inject
    public fun enableRemote(remote: Remote){
        remote.setListener(this)
    }

    public fun drive(){
        engine.start()
        Log.d(TAG, "driving...")
    }
}