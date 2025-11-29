package com.example.dagger2sample.car

import android.health.connect.datatypes.units.Power
import android.util.Log
import javax.inject.Inject
import javax.inject.Named

class PetrolEngine
    @Inject
    constructor(@Named("horse power") private var horsePower: Int,
        @Named("engine capacity") private var engineCapacity: Int)
    : Engine {
    companion object{
        private const val TAG= "Car"
    }

    override fun start() {
        Log.d(TAG, "Petrol engine started." +
                "\nHorsepower: $horsePower" +
                "\nEngine capacity: $engineCapacity")
    }
}