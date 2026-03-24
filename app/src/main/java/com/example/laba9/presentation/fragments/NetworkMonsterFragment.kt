package com.example.laba9.presentation.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.laba9.BattleDataManager
import com.example.laba9.R
import com.example.laba9.databinding.FragmentNetworkMonsterBinding
import com.example.laba9.presentation.states.NetworkUiState
import com.example.laba9.presentation.viewmodels.NetworkMonsterViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class NetworkMonsterFragment : Fragment() {

    private var _binding: FragmentNetworkMonsterBinding? = null
    private val binding get() = _binding!!

    private val viewModel: NetworkMonsterViewModel by viewModels()
    private var currentMonster: com.example.laba9.domain.models.Monster? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentNetworkMonsterBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupListeners()
        observeUiState()
    }

    private fun setupListeners() {
        binding.searchMonsterButton.setOnClickListener {
            val name = binding.monsterNameInput.text.toString().trim()
            if (name.isNotEmpty()) {
                viewModel.searchMonster(name)
            } else {
                Toast.makeText(requireContext(), "Введите имя монстра", Toast.LENGTH_SHORT).show()
            }
        }

        binding.cancelRequestButton.setOnClickListener {
            viewModel.cancelSearch()
            Toast.makeText(requireContext(), "Поиск отменен", Toast.LENGTH_SHORT).show()
        }

        binding.addToBattleButton.setOnClickListener {
            addMonsterToBattle()
        }
    }

    private fun observeUiState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(androidx.lifecycle.Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    when (state) {
                        is NetworkUiState.Idle -> showIdle()
                        is NetworkUiState.Loading -> showLoading()
                        is NetworkUiState.Success -> showMonsterInfo(state.monster)
                        is NetworkUiState.Error -> showError(state.message)
                    }
                }
            }
        }
    }

    private fun showIdle() {
        binding.progressBar.visibility = View.GONE
        binding.resultContainer.visibility = View.GONE
        binding.errorText.visibility = View.GONE
        binding.addToBattleButton.visibility = View.GONE
        binding.searchMonsterButton.isEnabled = true
        binding.cancelRequestButton.isEnabled = false
        binding.monsterNameInput.isEnabled = true
        currentMonster = null
    }

    private fun showLoading() {
        binding.progressBar.visibility = View.VISIBLE
        binding.resultContainer.visibility = View.GONE
        binding.errorText.visibility = View.GONE
        binding.addToBattleButton.visibility = View.GONE
        binding.searchMonsterButton.isEnabled = false
        binding.cancelRequestButton.isEnabled = true
        binding.monsterNameInput.isEnabled = false
    }

    private fun showMonsterInfo(monster: com.example.laba9.domain.models.Monster) {
        binding.progressBar.visibility = View.GONE
        binding.resultContainer.visibility = View.VISIBLE
        binding.errorText.visibility = View.GONE
        binding.addToBattleButton.visibility = View.VISIBLE
        binding.searchMonsterButton.isEnabled = true
        binding.cancelRequestButton.isEnabled = false
        binding.monsterNameInput.isEnabled = true
        currentMonster = monster

        binding.monsterNameText.text = monster.name

        val stats = buildString {
            appendLine("❤️ Хиты: ${monster.health}")
            appendLine("🛡️ Класс брони: ${monster.armorClass}")
            appendLine("⭐ Уровень опасности: ${monster.challengeRating}")
            appendLine("🏷️ Тип: ${monster.type}")
            if (monster.isLegendary) {
                appendLine("🌟 ЛЕГЕНДАРНЫЙ МОНСТР")
            }
        }
        binding.monsterStatsText.text = stats

        val typeInfo = "${monster.type} • CR ${monster.challengeRating} • AC ${monster.armorClass} • ❤️ ${monster.health} HP"
        binding.monsterTypeDescText.text = typeInfo

        Toast.makeText(requireContext(), "${monster.name} найден!", Toast.LENGTH_SHORT).show()
    }

    private fun showError(message: String) {
        binding.progressBar.visibility = View.GONE
        binding.resultContainer.visibility = View.GONE
        binding.errorText.visibility = View.VISIBLE
        binding.addToBattleButton.visibility = View.GONE
        binding.errorText.text = "Ошибка: $message"
        binding.searchMonsterButton.isEnabled = true
        binding.cancelRequestButton.isEnabled = false
        binding.monsterNameInput.isEnabled = true
        currentMonster = null
    }

    private fun addMonsterToBattle() {
        currentMonster?.let { monster ->
            val displayName = "${monster.name} (${monster.type})"

            if (BattleDataManager.addParticipant(displayName)) {
                BattleDataManager.saveToPrefs(requireContext())
                BattleDataManager.notifyDataChanged(requireContext())

                AlertDialog.Builder(requireContext())
                    .setTitle("Монстр добавлен!")
                    .setMessage("${monster.name} готов присоединиться к битве!\n\n" +
                            "Хиты: ${monster.health}\n" +
                            "КБ: ${monster.armorClass}\n" +
                            "CR: ${monster.challengeRating}")
                    .setPositiveButton("Отлично!") { _, _ ->
                        viewModel.resetState()
                        binding.monsterNameInput.text.clear()
                        showIdle()
                    }
                    .setNegativeButton("Остаться", null)
                    .show()
            } else {
                Toast.makeText(requireContext(), "Монстр уже есть в списке участников", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}