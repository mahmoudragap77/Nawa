package com.nawa.nawa.data.remote

import com.google.firebase.firestore.DocumentId
import com.nawa.nawa.data.Project
import com.nawa.nawa.data.ProjectType

data class ProjectDto(
    @DocumentId val id: String = "",
    val categoryId: Int = 0,
    val title: String = "",
    val description: String = "",
    val tagline: String? = null,
    val type: String = "",
    val raised: Long? = null,
    val goal: Long? = null,
    val endDate: String? = null,
    val beneficiariesPercent: Float = 0.9f,
    val imageUrl: String? = null
)

fun ProjectDto.toProject() = Project(
    id = id,
    categoryId = categoryId,
    title = title,
    description = description,
    tagline = tagline,
    type = runCatching { ProjectType.valueOf(type) }.getOrDefault(ProjectType.Monthly),
    raised = raised?.toInt(),
    goal = goal?.toInt(),
    endDate = endDate,
    beneficiariesPercent = beneficiariesPercent,
    imageUrl = imageUrl
)