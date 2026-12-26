package com.nawa.nawa.ui.projects

import com.nawa.nawa.data.Category
import com.nawa.nawa.data.Project
import com.nawa.nawa.data.ZAKAT_CALCULATOR_ID
import com.nawa.nawa.data.categories

data class ProjectsUiState(
    val projects: List<Project> = emptyList(),
    val selectedCategoryId: Int? = null,
    val isLoading: Boolean = true,
    val isError: Boolean = false,
) {
    val visibleProjects: List<Project>
        get() = selectedCategoryId?.let { id ->
            projects.filter { it.categoryId == id }
        } ?: projects

    val availableCategories: List<Category>
        get() = categories.filter { it.id != ZAKAT_CALCULATOR_ID }
}
