package com.example.project5

import android.util.Log
import java.util.TimerTask

class GameTimerTask : TimerTask {
    private lateinit var activity : MainActivity

    constructor( activity : MainActivity ) {
        this.activity = activity
    }

    override fun run( ) {

        if (activity.get_gameOver() == 0 ) {
             //Log.w( "MainActivity", "Inside run" )
            // update the model
            activity.updateModel()
            // update the view
            activity.updateView()
        }
    }
}