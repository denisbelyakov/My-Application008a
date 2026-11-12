package com.example.myapplication008.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.myapplication008.data.SharedPrefManager
import com.example.myapplication008.databinding.FragmentDashboardBinding

class DashboardFragment : Fragment() {

    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnRefresh.setOnClickListener {
            loadSavedProfileData()
        }

        loadSavedProfileData()
    }

    override fun onResume() {
        super.onResume()
        loadSavedProfileData()
    }

    private fun loadSavedProfileData() {
        val profile = SharedPrefManager.getPlayerProfile(requireContext())
        binding.tvPlayerName.text = "Jméno: ${profile.name.ifBlank { "Nezadáno" }}"
        binding.tvVipStatus.text = "Přepínač: ${if (profile.isVip) "Zapnuto" else "Vypnuto"}"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}