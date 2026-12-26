package com.nawa.nawa.di

import com.nawa.nawa.repository.DonationsRepository
import com.nawa.nawa.repository.FakeDonationsRepository
import com.nawa.nawa.repository.FirebaseProjectsRepository
import com.nawa.nawa.repository.ProjectsRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindDonationImp(
        fakeDonationsRepository: FakeDonationsRepository
    ): DonationsRepository

    @Binds
    @Singleton
    abstract fun bindProjectsRepository(impl: FirebaseProjectsRepository): ProjectsRepository
}

