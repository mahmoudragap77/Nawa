package com.nawa.nawa.data


data class Project(
    val id: String,
    val title: String,
    val description: String,
    val categoryId: Int,
    val type: ProjectType,
    val raised: Int? = null,   // لهدف التمويل بس
    val goal: Int? = null,
    val endDate: String? = null,
    val beneficiariesPercent: Float = 0.9f,
    val tagline: String? = null,
    val imageUrl: String? = null
)