package com.example.dagger2sample

import android.util.Log
import javax.inject.Inject

class Car @Inject constructor(_engine: Engine, _wheels: Wheels){

    companion object{
        private const val TAG= "Car"
    }

    private var engine = _engine
    private var wheels = _wheels

    public fun drive(){
        Log.d(TAG, "driving...")
    }
}