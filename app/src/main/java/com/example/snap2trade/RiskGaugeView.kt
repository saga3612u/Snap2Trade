package com.example.snap2trade

import android.content.Context
import android.graphics.*
import android.util.AttributeSet
import android.view.View
import kotlin.math.cos
import kotlin.math.sin

class RiskGaugeView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private val arcPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeWidth = 40f
        strokeCap = Paint.Cap.BUTT
    }

    private val needlePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.BLACK
        style = Paint.Style.FILL_AND_STROKE
        strokeWidth = 8f
    }

    private val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.BLACK
        textSize = 40f
        textAlign = Paint.Align.CENTER
        typeface = Typeface.DEFAULT_BOLD
    }

    private val rectF = RectF()
    private var riskLevel: Float = 50f // 0 to 100

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val width = width.toFloat()
        val height = height.toFloat()
        val radius = width.coerceAtMost(height * 2) / 2 - 40f
        val centerX = width / 2
        val centerY = height - 20f

        rectF.set(centerX - radius, centerY - radius, centerX + radius, centerY + radius)

        // Draw segments
        arcPaint.color = Color.parseColor("#4CAF50") // Low
        canvas.drawArc(rectF, 180f, 60f, false, arcPaint)

        arcPaint.color = Color.parseColor("#FFC107") // Medium
        canvas.drawArc(rectF, 240f, 60f, false, arcPaint)

        arcPaint.color = Color.parseColor("#F44336") // High
        canvas.drawArc(rectF, 300f, 60f, false, arcPaint)

        // Draw needle
        val angle = 180f + (riskLevel / 100f * 180f)
        val radian = Math.toRadians(angle.toDouble())
        val needleLen = radius - 20f
        val stopX = centerX + (needleLen * cos(radian)).toFloat()
        val stopY = centerY + (needleLen * sin(radian)).toFloat()

        canvas.drawLine(centerX, centerY, stopX, stopY, needlePaint)
        canvas.drawCircle(centerX, centerY, 15f, needlePaint)

        // Draw risk text
        val label = when {
            riskLevel < 33 -> "LOW"
            riskLevel < 66 -> "MEDIUM"
            else -> "HIGH"
        }
        canvas.drawText(label, centerX, centerY - 60f, textPaint)
    }

    fun setRiskLevel(level: Float) {
        riskLevel = level.coerceIn(0f, 100f)
        invalidate()
    }
}
