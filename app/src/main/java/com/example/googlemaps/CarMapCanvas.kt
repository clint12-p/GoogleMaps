package com.example.googlemaps

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.View

class CarMapCanvas @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    var userLat: Double = 0.0
    var userLon: Double = 0.0
    var carLat: Double? = null
    var carLon: Double? = null

    private var lastTouchX = 0f
    private var lastTouchY = 0f
    private var panX = 0f
    private var panY = 0f

    private val gridPaint = Paint().apply {
        color = Color.parseColor("#E0E6ED")
        strokeWidth = 3f
        style = Paint.Style.STROKE
    }

    private val radarPaint = Paint().apply {
        color = Color.parseColor("#6200EE")
        alpha = 25
        style = Paint.Style.FILL
    }

    private val userPaint = Paint().apply {
        color = Color.parseColor("#2196F3")
        style = Paint.Style.FILL
        isAntiAlias = true
    }

    private val userStrokePaint = Paint().apply {
        color = Color.WHITE
        strokeWidth = 6f
        style = Paint.Style.STROKE
        isAntiAlias = true
    }

    private val carPaint = Paint().apply {
        color = Color.parseColor("#E91E63")
        style = Paint.Style.FILL
        isAntiAlias = true
    }

    private val textPaint = Paint().apply {
        color = Color.parseColor("#333333")
        textSize = 36f
        isAntiAlias = true
        textAlign = Paint.Align.CENTER
        setShadowLayer(4f, 0f, 2f, Color.parseColor("#44000000"))
    }

    private val linePaint = Paint().apply {
        color = Color.parseColor("#FF9800")
        strokeWidth = 8f
        pathEffect = android.graphics.DashPathEffect(floatArrayOf(25f, 15f), 0f)
        style = Paint.Style.STROKE
        isAntiAlias = true
    }

    fun updateLocations(uLat: Double, uLon: Double, cLat: Double?, cLon: Double?) {
        userLat = uLat
        userLon = uLon
        carLat = cLat
        carLon = cLon
        invalidate()
    }

    override fun onTouchEvent(event: MotionEvent): Boolean {
        when (event.action) {
            MotionEvent.ACTION_DOWN -> {
                lastTouchX = event.x
                lastTouchY = event.y
                return true
            }
            MotionEvent.ACTION_MOVE -> {
                val dx = event.x - lastTouchX
                val dy = event.y - lastTouchY
                panX += dx
                panY += dy
                lastTouchX = event.x
                lastTouchY = event.y
                invalidate()
                return true
            }
            MotionEvent.ACTION_UP -> {
                performClick()
                return true
            }
        }
        return super.onTouchEvent(event)
    }

    override fun performClick(): Boolean {
        super.performClick()
        return true
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val width = width.toFloat()
        val height = height.toFloat()
        val centerX = (width / 2f) + panX
        val centerY = (height / 2f) + panY

        // Draw background radar circles
        val maxRadius = minOf(width, height) / 2f - 40f
        canvas.drawCircle(centerX, centerY, maxRadius, radarPaint)
        canvas.drawCircle(centerX, centerY, maxRadius * 0.66f, gridPaint)
        canvas.drawCircle(centerX, centerY, maxRadius * 0.33f, gridPaint)

        // Draw crosshair grid
        canvas.drawLine(0f, centerY, width, centerY, gridPaint)
        canvas.drawLine(centerX, 0f, centerX, height, gridPaint)

        // Draw Car if available
        if (carLat != null && carLon != null) {
            // Calculate relative offset (scaled)
            val dLat = (carLat!! - userLat) * 120000.0 // scaling factor
            val dLon = (carLon!! - userLon) * 120000.0

            val carX = centerX + dLon.toFloat()
            val carY = centerY - dLat.toFloat()

            // Draw connecting dashed line
            canvas.drawLine(centerX, centerY, carX, carY, linePaint)

            // Draw User (Center)
            canvas.drawCircle(centerX, centerY, 32f, userPaint)
            canvas.drawCircle(centerX, centerY, 32f, userStrokePaint)
            canvas.drawText("📍 You Are Here", centerX, centerY + 65f, textPaint)

            // Draw Car Marker
            canvas.drawCircle(carX, carY, 40f, carPaint)
            canvas.drawCircle(carX, carY, 40f, userStrokePaint)
            canvas.drawText("🚗 Parked Car", carX, carY + 75f, textPaint)
        } else {
            // Draw User only
            canvas.drawCircle(centerX, centerY, 36f, userPaint)
            canvas.drawCircle(centerX, centerY, 36f, userStrokePaint)
            canvas.drawText("📍 You Are Here (Tap 'I'm Parked Here')", centerX, centerY + 70f, textPaint)
        }
    }
}
