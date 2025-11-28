package com.example.dagger2sample.car

import android.util.Log
import javax.inject.Inject

class DieselEngine (private var horsePower: Int) : Engine {
    companion object{
        private const val TAG= "Car"
    }

    override fun start() {
        Log.d(TAG, "Diesel engine started. Horse powers: $horsePower")
    }
}