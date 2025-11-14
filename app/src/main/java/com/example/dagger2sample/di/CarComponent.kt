package com.example.dagger2sample.di

import com.example.dagger2sample.Car
import dagger.Component

//"the injector"
@Component
interface CarComponent {
    public fun getCar(): Car
}