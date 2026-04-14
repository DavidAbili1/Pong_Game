package com.example.project5

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.view.View

import android.graphics.Point
import android.util.Log
import android.widget.RelativeLayout
import android.widget.TextView

class GameView : View {
    private var width : Int = 0
    private var height : Int = 0
    private lateinit var paint : Paint
    private lateinit var game : Pong
    private lateinit var rl: RelativeLayout
    private lateinit var tv: TextView
    private var sw : Int = 0
    private var sh : Int = 0

    constructor(context : Context, w : Int, h : Int , sh : Int , sw : Int) : super (context) {
        paint = Paint()
        paint.color = Color.BLACK
        paint.strokeWidth = 20.0f
        paint.isAntiAlias = true
        paint.setTextSize(120f);
        this.width = w
        this.height = h
        this.sw = sw
        this .sh = sh

        game = Pong( 18, .3f, sh, sw,context )
        game.setBulletSpeed( width * .0006f )
        game.setDeltaTime( DELTA_TIME )
        game.setRect(610, 1950, width,height )

    }

    fun getGame( ) : Pong {
        return game
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val bulletCenter = game.getBulletCenter()
        val bulletRadius = game.getBulletRadius().toFloat()
        canvas.drawCircle(bulletCenter.x.toFloat() , bulletCenter.y.toFloat() + 14, bulletRadius, paint)

        canvas.drawRect(game.getRect(),paint)
       // Log.w("MainActivity","Draw " + game.getEnd())
        if (game.getEnd() == 1) {
            canvas.drawText("Score: " + game.getTotal (), 330f, 850f, paint);
            canvas.drawText("Best Score: " + game.getMax_Tot (), 200f, 1050f, paint);

        }

    }

    fun resetGame(){
        game.reset() //redraw the view
        //game.setRect(610, 1950, width ,height )
        postInvalidate()
    }


    companion object {

        val DELTA_TIME : Int = 5

    }
}