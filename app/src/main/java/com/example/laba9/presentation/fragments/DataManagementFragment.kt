package com.example.laba9.presentation.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.laba9.R
import com.example.laba9.databinding.FragmentDataManagementBinding
import com.example.laba9.presentation.states.DataManagementUiState
import com.example.laba9.presentation.viewmodels.DataManagementViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class DataManagementFragment : Fragment() {

    private var _binding: FragmentDataManagementBinding? = null
    private val binding get() = _binding!!

    private val viewModel: DataManagementViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDataManagementBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupButtons()
        observeUiState()

        viewModel.loadFileInfo()
    }

    private fun setupButtons() {
        binding.exportCsvButton.setOnClickListener {
            viewModel.exportToCsv()
        }
        binding.importCsvButton.setOnClickListener {
            viewModel.importFromCsv()
        }
        binding.exportXlsButton.setOnClickListener {
            viewModel.exportToXls()
        }
        binding.createBackupButton.setOnClickListener {
            viewModel.createBackup()
        }
        binding.restoreBackupButton.setOnClickListener {
            viewModel.restoreFromBackup()
        }
        binding.deleteCsvButton.setOnClickListener {
            viewModel.deleteCsv()
        }
        binding.deleteXlsButton.setOnClickListener {
            viewModel.deleteXls()
        }
        binding.deleteBackupButton.setOnClickListener {
            viewModel.deleteBackup()
        }
    }

    private fun observeUiState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(androidx.lifecycle.Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    when (state) {
                        is DataManagementUiState.Idle -> {
                            binding.messageText.visibility = View.GONE
                        }
                        is DataManagementUiState.FileInfo -> {
                            binding.csvInfoText.text = "CSV файл:\n${state.csvInfo}"
                            binding.xlsInfoText.text = "XLS файл:\n${state.xlsInfo}"
                            binding.binaryInfoText.text = "Резервная копия:\n${state.backupInfo}"
                            binding.messageText.visibility = View.GONE
                        }
                        is DataManagementUiState.Success -> {
                            binding.messageText.text = state.message
                            binding.messageText.visibility = View.VISIBLE
                            binding.messageText.setTextColor(android.graphics.Color.parseColor("#4CAF50"))
                            viewModel.clearMessage()
                        }
                        is DataManagementUiState.Error -> {
                            binding.messageText.text = state.message
                            binding.messageText.visibility = View.VISIBLE
                            binding.messageText.setTextColor(android.graphics.Color.parseColor("#F44336"))
                            viewModel.clearMessage()
                        }
                    }
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}