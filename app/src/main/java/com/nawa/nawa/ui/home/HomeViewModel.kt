package com.nawa.nawa.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nawa.nawa.repository.ProjectsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val projectRepository: ProjectsRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    private var loadJob: Job? = null
    private var featuredProjectId: String? = null

    init {
        load()
    }

    fun onRetry() = load()
    private fun load() {
        loadJob?.cancel()
        _uiState.update { it.copy(isLoading = true) }
        loadJob = viewModelScope.launch {
            projectRepository.getProjects().collect { list ->
                if (featuredProjectId == null || list.none { it.id == featuredProjectId }) {
                    featuredProjectId = list.randomOrNull()?.id
                }
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        featuredProject = list.find { project -> project.id == featuredProjectId },
                    )
                }
            }
        }
    }
}