package com.example.dagger2sample

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.dagger2sample.car.Car
import com.example.dagger2sample.di.DaggerActivityComponent
import javax.inject.Inject

class MainActivity : AppCompatActivity() {
    // field car will be created by dagger, so we need
    // to change CarComponent realisation
    @Inject lateinit var car1: Car
    @Inject lateinit var car2: Car

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        val component = DaggerActivityComponent.builder()
            .horsePower(120)
            .engineCapacity(1400)
            .appComponent((application as App).getComponent())
            .build()

        // this is our current activity and here we have variable car which is annotated with
        // @Inject and dagger knows how he should create Car object
        // main benefit is that we can have lots of members in this activity,
        // but will call only one method (for one activity) to init all of them

        component.inject(this)

        car1.drive()
        car2.drive()
    }
}