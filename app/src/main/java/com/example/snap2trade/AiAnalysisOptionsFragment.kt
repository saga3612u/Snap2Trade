package com.example.snap2trade

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class AiAnalysisOptionsFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_ai_analysis_options, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<ImageButton>(R.id.btnBack).setOnClickListener {
            findNavController().navigateUp()
        }

        // Both options lead to the preview screen for this demo
        view.findViewById<View>(R.id.cardCamera).setOnClickListener {
            findNavController().navigate(R.id.action_aiAnalysisOptionsFragment_to_aiAnalysisPreviewFragment)
        }

        view.findViewById<View>(R.id.cardGallery).setOnClickListener {
            findNavController().navigate(R.id.action_aiAnalysisOptionsFragment_to_aiAnalysisPreviewFragment)
        }
    }
}
