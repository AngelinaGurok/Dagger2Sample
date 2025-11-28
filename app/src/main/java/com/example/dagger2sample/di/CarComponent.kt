package com.example.dagger2sample.di

import com.example.dagger2sample.Car
import com.example.dagger2sample.MainActivity
import dagger.Component

// "the injector"
@Component (modules = [WheelsModule::class])
interface CarComponent {
    // we don't need method which will return our car object, but
    // we need method which will get activity and inject the member
    // variables which are annotated with @Inject
    fun inject(mainActivity: MainActivity)
}