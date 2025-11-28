package com.example.dagger2sample.car


import android.util.Log
import javax.inject.Inject

class Remote @Inject constructor() {
    companion object{
        private const val TAG = "Car"
    }

    public fun setListener(car: Car){
        Log.d(TAG, "Remote connected")
    }
}