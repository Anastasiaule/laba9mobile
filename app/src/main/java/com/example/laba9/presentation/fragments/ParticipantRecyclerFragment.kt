package com.example.laba9.presentation.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.laba9.R
import com.example.laba9.databinding.FragmentParticipantRecyclerBinding
import com.example.laba9.domain.models.Participant
import com.example.laba9.presentation.adapters.ParticipantAdapter
import com.example.laba9.presentation.states.ParticipantRecyclerUiState
import com.example.laba9.presentation.viewmodels.ParticipantRecyclerViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class ParticipantRecyclerFragment : Fragment() {

    private var _binding: FragmentParticipantRecyclerBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: ParticipantAdapter
    private val viewModel: ParticipantRecyclerViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentParticipantRecyclerBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        setupSwipeToAdd()
        observeUiState()
    }

    private fun setupRecyclerView() {
        adapter = ParticipantAdapter(
            onItemClick = { participant ->
                showUpdateDialog(participant)
            },
            onDeleteClick = { participant, _ ->
                showDeleteDialog(participant)
            }
        )
        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        binding.recyclerView.adapter = adapter
    }

    private fun setupSwipeToAdd() {
        val swipeCallback = object : ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.UP or ItemTouchHelper.DOWN) {
            override fun onMove(
                recyclerView: androidx.recyclerview.widget.RecyclerView,
                viewHolder: androidx.recyclerview.widget.RecyclerView.ViewHolder,
                target: androidx.recyclerview.widget.RecyclerView.ViewHolder
            ): Boolean = false

            override fun onSwiped(viewHolder: androidx.recyclerview.widget.RecyclerView.ViewHolder, direction: Int) {
                showAddDialog()
                adapter.notifyItemChanged(viewHolder.adapterPosition)
            }
        }

        ItemTouchHelper(swipeCallback).attachToRecyclerView(binding.recyclerView)
    }

    private fun observeUiState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(androidx.lifecycle.Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    when (state) {
                        is ParticipantRecyclerUiState.Loading -> showLoading()
                        is ParticipantRecyclerUiState.Success -> showParticipants(state.participants)
                        is ParticipantRecyclerUiState.Error -> showError(state.message)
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

    private fun showParticipants(participants: List<Participant>) {
        binding.progressBar.visibility = View.GONE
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
        binding.progressBar.visibility = View.GONE
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
    }

    private fun showAddDialog() {
        val input = EditText(requireContext())
        AlertDialog.Builder(requireContext())
            .setTitle("Добавить участника")
            .setMessage("Введите имя:")
            .setView(input)
            .setPositiveButton("Добавить") { _, _ ->
                val name = input.text.toString().trim()
                if (name.isNotEmpty()) {
                    viewModel.addParticipant(name)
                }
            }
            .setNegativeButton("Отмена", null)
            .show()
    }

    private fun showUpdateDialog(participant: Participant) {
        val input = EditText(requireContext())
        input.setText(participant.name)

        AlertDialog.Builder(requireContext())
            .setTitle("Редактировать")
            .setMessage("Введите новое имя:")
            .setView(input)
            .setPositiveButton("Сохранить") { _, _ ->
                val newName = input.text.toString().trim()
                if (newName.isNotEmpty() && newName != participant.name) {
                    viewModel.updateParticipant(participant.name, newName)
                }
            }
            .setNegativeButton("Отмена", null)
            .show()
    }

    private fun showDeleteDialog(participant: Participant) {
        AlertDialog.Builder(requireContext())
            .setTitle("Удалить")
            .setMessage("Удалить ${participant.name}?")
            .setPositiveButton("Да") { _, _ ->
                viewModel.deleteParticipant(participant)
            }
            .setNegativeButton("Отмена", null)
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}