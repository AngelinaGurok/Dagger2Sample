package com.example.dagger2sample

import android.util.Log

class Car {
    companion object{
        private const val TAG= "Car"
    }
    private var engine: Engine
    private var wheels: Wheels

    constructor(engine: Engine, wheels: Wheels){
        this.engine = engine
        this.wheels = wheels
    }
    
    public fun drive(){
        Log.d(TAG, "driving...")
    }
}