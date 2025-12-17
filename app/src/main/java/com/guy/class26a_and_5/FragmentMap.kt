package com.guy.class26a_and_5

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.guy.class26a_and_5.databinding.FragmentListBinding
import com.guy.class26a_and_5.databinding.FragmentMapBinding

class FragmentMap : Fragment() {

    private var _binding: FragmentMapBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentMapBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.lblInfo.text = "Map Created"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    fun zoom(lat: Double, lon: Double) {
        binding.lblInfo.text = "Zoom to $lat, $lon"
    }
}
