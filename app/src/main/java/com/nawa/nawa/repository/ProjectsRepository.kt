package com.nawa.nawa.repository

import com.nawa.nawa.data.Project
import kotlinx.coroutines.flow.Flow

interface ProjectsRepository {
    fun getProjects(): Flow<List<Project>>

    fun getProject(id: String): Flow<Project?>
}


