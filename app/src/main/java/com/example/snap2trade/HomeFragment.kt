package com.example.snap2trade

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class HomeFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_home, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        view.findViewById<View>(R.id.ivNotification)?.setOnClickListener {
            findNavController().navigate(R.id.action_navigation_home_to_notification_screen)
        }

        view.findViewById<View>(R.id.btnUploadChart)?.setOnClickListener {
            findNavController().navigate(R.id.action_navigation_home_to_aiAnalysisOptionsFragment)
        }
    }
}