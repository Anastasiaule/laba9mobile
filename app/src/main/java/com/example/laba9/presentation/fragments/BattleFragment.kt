package com.example.laba9.presentation.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.laba9.R
import com.example.laba9.databinding.FragmentBattleBinding
import com.example.laba9.presentation.adapters.ParticipantAdapter
import com.example.laba9.presentation.states.BattleUiState
import com.example.laba9.presentation.viewmodels.BattleViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class BattleFragment : Fragment() {

    private var _binding: FragmentBattleBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: ParticipantAdapter
    private val viewModel: BattleViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBattleBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        binding.lifecycleOwner = viewLifecycleOwner
        binding.viewModel = viewModel

        // Переменная isLoading для DataBinding (ProgressBar)
        // Будем обновлять её при изменении состояния

        setupRecyclerView()
        setupListeners()
        observeUiState()
    }

    private fun setupRecyclerView() {
        adapter = ParticipantAdapter(
            onItemClick = { participant ->
                showStatusDialog(participant.name)
            },
            onDeleteClick = { participant, _ ->
                viewModel.deleteParticipant(participant)
            }
        )
        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = adapter
    }

    private fun setupListeners() {
        binding.addButton.setOnClickListener {
            val name = binding.inputName.text.toString().trim()
            if (name.isNotEmpty()) {
                viewModel.addParticipant(name)
                binding.inputName.text.clear()
            } else {
                Toast.makeText(requireContext(), "Введите имя", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun observeUiState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(androidx.lifecycle.Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    when (state) {
                        is BattleUiState.Loading -> {
                            // DataBinding: обновляем переменную isLoading
                            binding.isLoading = true
                            showContent(false)
                        }
                        is BattleUiState.Success -> {
                            // DataBinding: обновляем переменную isLoading
                            binding.isLoading = false
                            showParticipants(state.participants)
                        }
                        is BattleUiState.Error -> {
                            // DataBinding: обновляем переменную isLoading
                            binding.isLoading = false
                            showError(state.message)
                        }
                    }
                }
            }
        }
    }

    private fun showContent(show: Boolean) {
        if (show) {
            binding.recyclerView.visibility = View.VISIBLE
            binding.emptyText.visibility = View.GONE
        } else {
            binding.recyclerView.visibility = View.GONE
            binding.emptyText.visibility = View.GONE
        }
    }

    private fun showParticipants(participants: List<com.example.laba9.domain.models.Participant>) {
        if (participants.isEmpty()) {
            binding.recyclerView.visibility = View.GONE
            binding.emptyText.visibility = View.VISIBLE
        } else {
            binding.recyclerView.visibility = View.VISIBLE
            binding.emptyText.visibility = View.GONE
            adapter.updateData(participants)
        }
    }

    private fun showError(message: String) {
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
        viewModel.clearError()
    }

    private fun showStatusDialog(name: String) {
        val statuses = listOf(
            "Отравлен", "Оглушен", "Испуган", "Невидим",
            "Очарован", "Лежащий", "Схваченный", "Концентрация"
        )

        val prefs = requireContext().getSharedPreferences("status_prefs", android.content.Context.MODE_PRIVATE)

        val dialogView = layoutInflater.inflate(R.layout.dialog_status, null)
        val container = dialogView.findViewById<LinearLayout>(R.id.statusContainer)
        val title = dialogView.findViewById<TextView>(R.id.statusTitle)
        title.text = "Статусы: $name"

        statuses.forEach { status ->
            val checkBox = CheckBox(requireContext()).apply {
                text = status
                isChecked = prefs.getBoolean("${name}_$status", false)
                setOnCheckedChangeListener { _, isChecked ->
                    prefs.edit().putBoolean("${name}_$status", isChecked).apply()
                }
            }
            container.addView(checkBox)
        }

        androidx.appcompat.app.AlertDialog.Builder(requireContext())
            .setView(dialogView)
            .setPositiveButton("Закрыть", null)
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}