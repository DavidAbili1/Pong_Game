package com.example.project5
import android.content.Context
import android.content.SharedPreferences
import android.graphics.Point
import android.graphics.Rect
import android.media.SoundPool
import android.util.Log
import java.util.*
import kotlin.math.max

class Pong {

    private var deltaTime = 0 // in milliSeconds
    private var bulletCenter: Point = Point(520,0)
    private var bulletSpeed = 0f
    private var bulletRadius = 0
    private var rect : Rect = Rect(0,0,0,0)
    private var bounceAngle: Float = 0.0f
    private var screenW = 0
    private var screenH = 0
    private var xDir : Boolean = true
    private var yDir : Boolean = true

    private var max_total : Int = 0
    private var total : Int = 0
    private var end : Int = 0

    private var pool : SoundPool
    private var soundHitId : Int = 0
    private var context : Context

    constructor( newBulletRadius: Int, newBulletSpeed: Float, h : Int, w : Int, context: Context ) {
        setBulletRadius(newBulletRadius)
        setBulletSpeed(newBulletSpeed)
        screenW = w
        screenH = h
        bounceAngle = Math.PI.toFloat() / 4
        this.context = context

        var pref : SharedPreferences =
            context.getSharedPreferences( context.packageName + "_preferences" , Context.MODE_PRIVATE )
        setTOT( pref.getInt(PREFERENCE_TOTAL.toString(), 0 ) )

        var builder : SoundPool.Builder = SoundPool.Builder()
        pool = builder.build()
        soundHitId = pool.load(context, R.raw.hit, 1)
    }


    fun reset() : Unit{
        total = 0
        bulletCenter = Point(520,0)
        end = 0
    }

    fun getEnd() : Int {
        return end
    }

    fun setEnd(e : Int ) {
        end = e
    }

    fun setTOT (t : Int) {
        max_total = t
    }

    fun getBulletCenter(): Point {
        return bulletCenter!!
    }

    fun getRect(): Rect {
        return rect
    }

    fun setRect(x: Int, y: Int, v : Int, w : Int ) {
        rect = Rect(x,y,v,w)
    }

    fun setBulletCenter (x : Int, y : Int) {
        bulletCenter.x = x
        bulletCenter.y = y
    }

    fun setBulletRadius(newBulletRadius: Int) {
        if (newBulletRadius > 0)
            bulletRadius = newBulletRadius
    }

    fun getBulletRadius() : Int {
           return bulletRadius
    }

    fun setBulletSpeed(newBulletSpeed: Float) {
        if (newBulletSpeed > 0)
            bulletSpeed = newBulletSpeed
    }

    fun setDeltaTime(newDeltaTime: Int) {
        if (newDeltaTime > 0)
            deltaTime = newDeltaTime
    }

    fun iter () : Boolean {

        // Log.w( "MainActivity", "rect = " + rect!! )
        var temp : Rect = Rect( bulletCenter.x - bulletRadius, bulletCenter.y - bulletRadius,
            bulletCenter.x + bulletRadius, bulletCenter.y + bulletRadius )
        // Log.w( "MainActivity", "ball = " + temp )
        if(rect.intersects(
                bulletCenter.x - bulletRadius, bulletCenter.y - bulletRadius,
                bulletCenter.x + bulletRadius, bulletCenter.y + bulletRadius)) {
            total += 1
            playSound(soundHitId)
            if(total >= max_total)
                max_total = total
            return true
        } else {
            return false
        }
    }

    fun getMax_Tot () : Int  {
        return max_total
    }

    fun getTotal() : Int {
        return total
    }

    fun end() : Boolean {
        if (bulletCenter!!.y >= 1950) {
           // Log.w("MainActivity", "Total:" + max_total)
            return true
        }
        return false
    }

    fun moveBullet() {
        // Log.w("MainActivity", "inside moveBullet")
        if ( bulletCenter!!.x <= 0) {
            xDir = true
        } else if ( bulletCenter!!.x >= screenW) {
            xDir = false
        }

        if ( bulletCenter!!.y <= 0) {
            yDir = true
        } else if (iter()) {
            yDir = false
        }

         if( xDir == true ) {
             bulletCenter!!.x += (3 * bulletSpeed * Math.cos(bounceAngle.toDouble()) * deltaTime).toInt()
         } else {
             bulletCenter!!.x -= (3 * bulletSpeed * Math.cos(bounceAngle.toDouble()) * deltaTime).toInt()
         }

         if(yDir == false ) {
             Log.w("MainActivity", "false")
             bulletCenter!!.y -= (3 * bulletSpeed * Math.sin(bounceAngle.toDouble()) * deltaTime).toInt()
         } else {
            // Log.w("MainActivity", "true")
            bulletCenter!!.y += (3 * bulletSpeed * Math.sin(bounceAngle.toDouble()) * deltaTime).toInt()
         }
    }

    fun setPreferences( context : Context) {
        var pref : SharedPreferences =
            context.getSharedPreferences( context.packageName + "_preferences" , Context.MODE_PRIVATE )
        var editor : SharedPreferences.Editor = pref.edit()

        editor.putInt(PREFERENCE_TOTAL, max_total )


        editor.commit()
    }

    fun playSound( soundId : Int){
        pool.play(soundId, 1.0f, 1.0f, 0, 0, 1.0f)
    }

    companion object {
        private const val PREFERENCE_TOTAL : String = "max_total"
    }
}
