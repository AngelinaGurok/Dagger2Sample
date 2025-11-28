package com.example.dagger2sample.car

import android.util.Log

//let's imagine we don't on this class
class Tires {
    companion object{
        private const val TAG = "Car"
    }

    public fun inflate(){
        Log.d(TAG, "Tires inflated...")
    }
}