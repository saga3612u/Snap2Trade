package com.example.snap2trade

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class ReviewOrderFragment : Fragment() {

    private var holding: Holding? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            holding = it.getParcelable("holding")
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_review_order, container, false)
    }

    @SuppressLint("ClickableViewAccessibility")
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        holding?.let { h ->
            view.findViewById<ImageView>(R.id.ivStockIcon).setImageResource(h.iconRes)
            view.findViewById<TextView>(R.id.tvStockName).text = h.name
            view.findViewById<TextView>(R.id.tvStockFullName).text = h.fullName
            view.findViewById<TextView>(R.id.tvCurrentPrice).text = "$${String.format("%.2f", h.price)}"
            
            val sign = if (h.changePercent >= 0) "+" else ""
            view.findViewById<TextView>(R.id.tvPriceChange).text = "$sign${String.format("%.2f", h.changePercent)}%"
        }

        view.findViewById<ImageButton>(R.id.btnBack).setOnClickListener {
            findNavController().navigateUp()
        }

        val btnSwipe = view.findViewById<View>(R.id.btnSwipe)
        val swipeThreshold = 300f // Distance to trigger order

        btnSwipe.setOnTouchListener(object : View.OnTouchListener {
            private var initialY = 0f
            private var dY = 0f

            override fun onTouch(v: View, event: MotionEvent): Boolean {
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        initialY = v.y
                        dY = v.y - event.rawY
                        return true
                    }
                    MotionEvent.ACTION_MOVE -> {
                        val newY = event.rawY + dY
                        // Only allow upward movement
                        if (newY < initialY) {
                            v.y = newY
                        }
                        return true
                    }
                    MotionEvent.ACTION_UP -> {
                        if (initialY - v.y > swipeThreshold) {
                            // Successful swipe
                            v.animate()
                                .translationY(-500f)
                                .alpha(0f)
                                .setDuration(200)
                                .withEndAction {
                                    findNavController().navigate(R.id.action_reviewOrderFragment_to_orderConfirmedFragment)
                                }
                                .start()
                        } else {
                            // Snap back
                            v.animate()
                                .y(initialY)
                                .setDuration(200)
                                .start()
                        }
                        return true
                    }
                }
                return false
            }
        })
    }
}
