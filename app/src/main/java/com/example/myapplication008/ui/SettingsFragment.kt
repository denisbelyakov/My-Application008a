package com.example.myapplication008.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.myapplication008.data.SharedPrefManager
import com.example.myapplication008.databinding.FragmentSettingsBinding

class SettingsFragment : Fragment() {

    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!

    private var clickCount = 0

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Force ProgressBar to render on Main Thread Canvas (Software Layer)
        // so that Thread.sleep(3000) visibly halts/freezes the ProgressBar animation!
        binding.progressBarSpinning.setLayerType(View.LAYER_TYPE_SOFTWARE, null)

        // Load existing settings into fields
        loadCurrentSettings()

        // Navazující úkol: Nezávislý interaktivní prvek
        binding.btnInteractive.setOnClickListener {
            clickCount++
            binding.btnInteractive.text = "Klikací tlačítko (Počet: $clickCount)"
        }

        // Tlačítko Uložit (Část A: Thread.sleep 3000, SharedPreferences, Toast)
        binding.btnSave.setOnClickListener {
            val name = binding.etPlayerName.text.toString().trim()
            val isVip = binding.switchVip.isChecked

            // 1. Simulace těžké práce - zaseknutí aplikace na 3 sekundy
            Thread.sleep(3000)

            // 2. Synchronní uložení přes SharedPreferences
            SharedPrefManager.savePlayerProfileSync(
                context = requireContext(),
                name = name,
                isVip = isVip,
                soundEnabled = true,
                timestamp = System.currentTimeMillis().toString()
            )

            // 3. Výsledek oznamte pomocí Toastu
            Toast.makeText(requireContext(), "Profil uložen!", Toast.LENGTH_SHORT).show()
        }
    }

    private fun loadCurrentSettings() {
        val profile = SharedPrefManager.getPlayerProfile(requireContext())
        if (profile.name.isNotEmpty()) {
            binding.etPlayerName.setText(profile.name)
        }
        binding.switchVip.isChecked = profile.isVip
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}