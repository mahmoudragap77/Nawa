package com.nawa.nawa.repository

import com.nawa.nawa.data.Project
import com.nawa.nawa.data.projects
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import java.io.IOException
import javax.inject.Inject
import kotlin.time.Duration.Companion.milliseconds

private const val SIMULATE_ERROR = false //  true عشان تجرّب شاشة الخطأ


class FakeProjectsRepository @Inject constructor() : ProjectsRepository {

    override fun getProjects(): Flow<List<Project>> = flow {
        delay(800.milliseconds)
        if (SIMULATE_ERROR) throw IOException("fake network error")
        emit(projects)
    }

    override fun getProject(id: String): Flow<Project?> =
        getProjects().map { list -> list.find { it.id == id } }
}