package com.nawa.nawa.ui.projects

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nawa.nawa.data.Project
import com.nawa.nawa.repository.ProjectsRepository
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ProjectDetailsUiState(
    val isLoading: Boolean = true,
    val isError: Boolean = false,
    val project: Project? = null,
)

@HiltViewModel(assistedFactory = ProjectDetailsViewModel.Factory::class)
class ProjectDetailsViewModel @AssistedInject constructor(
    @Assisted private val projectId: String,
    private val repository: ProjectsRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProjectDetailsUiState())
    val uiState: StateFlow<ProjectDetailsUiState> = _uiState.asStateFlow()

    private var loadJob: Job? = null

    init {
        load()
    }

    private fun load() {
        loadJob?.cancel()
        _uiState.update { it.copy(isLoading = true) }
        loadJob = viewModelScope.launch {
            repository.getProject(projectId)
                .catch {
                    _uiState.update { it.copy(isLoading = false, isError = true) }
                }
                .collect { project ->
                    _uiState.update { it.copy(isLoading = false, project = project) }
                }
        }
    }

    fun onRetry() = load()

    @AssistedFactory
    interface Factory {
        fun create(projectId: String): ProjectDetailsViewModel
    }
}