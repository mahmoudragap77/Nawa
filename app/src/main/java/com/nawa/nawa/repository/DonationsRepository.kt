package com.nawa.nawa.repository

import com.nawa.nawa.data.Donation
import com.nawa.nawa.data.MonthlySponsorship
import kotlinx.coroutines.flow.Flow

interface DonationsRepository {

    fun getDonations(): Flow<List<Donation>>

    fun getActiveSponsorship(): Flow<MonthlySponsorship?>
}