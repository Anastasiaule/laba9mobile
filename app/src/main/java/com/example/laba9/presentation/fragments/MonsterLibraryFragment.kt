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
import com.example.laba9.databinding.FragmentMonsterLibraryBinding
import com.example.laba9.domain.models.Monster
import com.example.laba9.presentation.adapters.MonsterAdapter
import com.example.laba9.presentation.states.MonsterUiState
import com.example.laba9.presentation.viewmodels.MonsterLibraryViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MonsterLibraryFragment : Fragment() {

    private var _binding: FragmentMonsterLibraryBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: MonsterAdapter
    private val viewModel: MonsterLibraryViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMonsterLibraryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        setupListeners()
        observeUiState()
    }

    private fun setupRecyclerView() {
        adapter = MonsterAdapter(
            onItemClick = { monster ->
                showMonsterDetails(monster)
            },
            onDeleteClick = { monster, _ ->
                viewModel.deleteMonster(monster)
            }
        )
        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = adapter
    }

    private fun setupListeners() {
        binding.fabAddMonster.setOnClickListener {
            showAddMonsterDialog()
        }
    }

    private fun observeUiState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(androidx.lifecycle.Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    when (state) {
                        is MonsterUiState.Loading -> showLoading()
                        is MonsterUiState.Success -> showMonsters(state.monsters)
                        is MonsterUiState.Error -> showError(state.message)
                    }
                }
            }
        }
    }

    private fun showLoading() {
        binding.progressBar.visibility = View.VISIBLE
        binding.recyclerView.visibility = View.GONE
        binding.emptyText.visibility = View.GONE
    }

    private fun showMonsters(monsters: List<Monster>) {
        binding.progressBar.visibility = View.GONE
        if (monsters.isEmpty()) {
            binding.recyclerView.visibility = View.GONE
            binding.emptyText.visibility = View.VISIBLE
        } else {
            binding.recyclerView.visibility = View.VISIBLE
            binding.emptyText.visibility = View.GONE
            adapter.updateData(monsters)
        }
    }

    private fun showError(message: String) {
        binding.progressBar.visibility = View.GONE
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
    }

    private fun showAddMonsterDialog() {
        val dialogView = layoutInflater.inflate(R.layout.dialog_add_monster, null)
        val inputName = dialogView.findViewById<EditText>(R.id.inputName)
        val inputType = dialogView.findViewById<EditText>(R.id.inputType)
        val inputHealth = dialogView.findViewById<EditText>(R.id.inputHealth)
        val inputDamage = dialogView.findViewById<EditText>(R.id.inputDamage)
        val inputDescription = dialogView.findViewById<EditText>(R.id.inputDescription)

        androidx.appcompat.app.AlertDialog.Builder(requireContext())
            .setTitle("Добавить монстра")
            .setView(dialogView)
            .setPositiveButton("Добавить") { _, _ ->
                val name = inputName.text.toString().trim()
                val type = inputType.text.toString().trim()
                val health = inputHealth.text.toString().trim().toIntOrNull() ?: 0
                val damage = inputDamage.text.toString().trim().toIntOrNull() ?: 0
                val description = inputDescription.text.toString().trim()

                if (name.isNotEmpty() && type.isNotEmpty() && health > 0 && damage > 0) {
                    val monster = Monster(
                        name = name,
                        type = type,
                        health = health,
                        damage = damage,
                        description = description
                    )
                    viewModel.addMonster(monster)
                } else {
                    Toast.makeText(requireContext(), "Заполните все поля", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Отмена", null)
            .show()
    }

    private fun showMonsterDetails(monster: Monster) {
        val message = """
            Имя: ${monster.name}
            Тип: ${monster.type}
            Здоровье: ${monster.health}
            Урон: ${monster.damage}
            ${if (monster.description.isNotEmpty()) "Описание: ${monster.description}" else "Описание отсутствует"}
        """.trimIndent()

        androidx.appcompat.app.AlertDialog.Builder(requireContext())
            .setTitle("Информация о монстре")
            .setMessage(message)
            .setPositiveButton("Редактировать") { _, _ ->
                showEditMonsterDialog(monster)
            }
            .setNegativeButton("Закрыть", null)
            .setNeutralButton("Удалить") { _, _ ->
                viewModel.deleteMonster(monster)
            }
            .show()
    }

    private fun showEditMonsterDialog(monster: Monster) {
        val dialogView = layoutInflater.inflate(R.layout.dialog_add_monster, null)
        val inputName = dialogView.findViewById<EditText>(R.id.inputName)
        val inputType = dialogView.findViewById<EditText>(R.id.inputType)
        val inputHealth = dialogView.findViewById<EditText>(R.id.inputHealth)
        val inputDamage = dialogView.findViewById<EditText>(R.id.inputDamage)
        val inputDescription = dialogView.findViewById<EditText>(R.id.inputDescription)

        inputName.setText(monster.name)
        inputType.setText(monster.type)
        inputHealth.setText(monster.health.toString())
        inputDamage.setText(monster.damage.toString())
        inputDescription.setText(monster.description)

        androidx.appcompat.app.AlertDialog.Builder(requireContext())
            .setTitle("Редактировать монстра")
            .setView(dialogView)
            .setPositiveButton("Сохранить") { _, _ ->
                val updatedMonster = monster.copy(
                    name = inputName.text.toString().trim(),
                    type = inputType.text.toString().trim(),
                    health = inputHealth.text.toString().trim().toIntOrNull() ?: monster.health,
                    damage = inputDamage.text.toString().trim().toIntOrNull() ?: monster.damage,
                    description = inputDescription.text.toString().trim()
                )
                viewModel.addMonster(updatedMonster)
            }
            .setNegativeButton("Отмена", null)
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}