package com.example.project5

/*DONE AS A GROUP
* David Albili
* Andrew Chen */

import android.graphics.Rect
import android.os.Bundle
import android.util.Log
import android.view.MotionEvent
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import java.util.Timer

class MainActivity : AppCompatActivity(), View.OnTouchListener {

    private lateinit var gameView : GameView
    private var startXLeft : Int  = 0
    private var startXRight : Int  = 0
    private var startTouchX : Int  = 0
    private lateinit var game : Pong
    private var start = false
    private var height : Int = 0
    private var gameOver = 0
    private var gameTimer : Timer? = null

    private var statusBarHeight : Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        var swidth : Int = resources.displayMetrics.widthPixels
        var rectangle : Rect = Rect(0,0,0,0)
        statusBarHeight  = rectangle.top
        gameView = GameView( this, 500, 1930,height - statusBarHeight,swidth)
        game = gameView.getGame( )

        setContentView( gameView )
        gameView.setOnTouchListener(this)

    }


    fun animate( ) {
        //removing other instantiations of timer to prevent stacking of timers causing speed increases
        gameTimer?.cancel()
        gameTimer = Timer( )
        var task : GameTimerTask = GameTimerTask( this )

        gameTimer?.schedule(task, 0, GameView.DELTA_TIME.toLong())
    }

    fun updateModel( ) {
        if (gameOver == 0) {
            if (!game.end()) {
                game.moveBullet()
            } else {
                gameOver = 1
                game.setEnd(1)
                //gameView = GameView(this, 500, 1930, height - statusBarHeight, swidth)
                animate()
            }

        }
        game.setPreferences(this)
    }

    fun get_gameOver() : Int {
        return gameOver
    }

    fun updateView( ) {
        gameView.postInvalidate()
    }

    override fun onTouch(p0: View?, p1: MotionEvent?): Boolean {
        if (!start) {
            start = true

            animate()
        }

        if (p1 != null) {
            if (p1.action == MotionEvent.ACTION_DOWN) {
                startXLeft = game.getRect().left
                startXRight = game.getRect().right
                startTouchX = p1.rawX.toInt()
            } else if (p1.action == MotionEvent.ACTION_MOVE) {
                //moves the rectangle doesnt always work
                val deltaX = p1.rawX.toInt() - startTouchX
                val newLeft = startXLeft + deltaX
                val newRight = startXRight + deltaX
                game.setRect(newLeft, 1950, newRight, 1930)
                game.setRect(newRight, 1930, newLeft, 1950)
            }
        }

        //reset game after touching it again
        if(game.end()){
            if (p1 !=null && p1.action == MotionEvent.ACTION_DOWN){
                gameView.resetGame()
                gameOver = 0
                start = false
                animate()
            }
        }
    return true
    }

//
//        if( p1 !=  null ) {
//            if( p1.action == MotionEvent.ACTION_DOWN ) {
//                startX = game.getRect().left
//                startY = game.getRect().right
//                startTouchX = p1.rawX.toInt()
//                Log.w("MainActivity", "w "+ startX)
//                Log.w("MainActivity", "s "+ startTouchX)
//                startTouchY = startTouchX - startX
//                Log.w("MainActivity", "z "+ startTouchY)
//            } else if( p1.action == MotionEvent.ACTION_MOVE ) {
//                //moves the rectangle doesnt always work
//                val deltaX = p1.rawX.toInt() - startTouchX
//                val newLeft = startX + deltaX
//                val newRight = startY + deltaX
////                game.setRect(newLeft, 1950, newRight, 1930)
////                game.setRect(newRight, 1930, newLeft, 1950)
//                game.setRect(game.getRect().right, 1930, game.getRect().left - startTouchY, 1950)
//
//            }
//        }
//
//        return true
//    }

}