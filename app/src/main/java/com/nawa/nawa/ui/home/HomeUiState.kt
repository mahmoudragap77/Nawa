package com.nawa.nawa.ui.home

import com.nawa.nawa.data.Project

data class HomeUiState(
    val isLoading: Boolean = true,
    val isError: Boolean = false,
    val featuredProject: Project? = null,
)
