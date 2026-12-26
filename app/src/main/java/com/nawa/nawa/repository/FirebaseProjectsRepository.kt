package com.nawa.nawa.repository

import com.google.firebase.firestore.FirebaseFirestore
import com.nawa.nawa.data.Project
import com.nawa.nawa.data.remote.ProjectDto
import com.nawa.nawa.data.remote.toProject
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class FirebaseProjectsRepository @Inject constructor(
    private val fireStoreDB: FirebaseFirestore
) : ProjectsRepository {
    override fun getProjects(): Flow<List<Project>> = callbackFlow {
        val registration = fireStoreDB.collection("projects")
            .addSnapshotListener { snapshots, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                val projects = snapshots
                    ?.toObjects(ProjectDto::class.java)
                    ?.map { it.toProject() }
                    ?: emptyList()
                trySend(projects)
            }
        awaitClose { registration.remove() } // لما الـ Flow يتقفل، شيل الـ listener
    }

    override fun getProject(id: String): Flow<Project?> =
        getProjects().map { list -> list.find { it.id == id } }
}