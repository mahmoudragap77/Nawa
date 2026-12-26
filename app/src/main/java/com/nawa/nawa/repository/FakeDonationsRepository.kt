package com.nawa.nawa.repository

import com.nawa.nawa.data.Donation
import com.nawa.nawa.data.DonationStatus
import com.nawa.nawa.data.MonthlySponsorship
import com.nawa.nawa.data.PaymentMethod
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import java.io.IOException
import javax.inject.Inject

class FakeDonationsRepository @Inject constructor() : DonationsRepository {

    private val donations = listOf(
        Donation(
            id = 1,
            projectId = "3",
            title = "بطانية الشتاء",
            amount = 50,
            date = "12 نوفمبر 2026",
            paymentMethod = PaymentMethod.VODAFONE_CASH,
            receiptNumber = "10234",
            status = DonationStatus.CONFIRMED,
            update = "تحديث عام من الجمعية، دون أسماء أو صور المستفيدين",
        ),
        Donation(
            id = 2,
            projectId = "5",
            title = "زكاة المال",
            amount = 500,
            date = "28 نوفمبر 2026",
            paymentMethod = PaymentMethod.INSTA_PAY,
            receiptNumber = null,
            status = DonationStatus.PENDING,
        ),
    )
    private val sponsorship = MonthlySponsorship(
        title = "كفالة الأيتام",
        amount = 300,
        nextDate = "1 يناير 2027",
    )

    private val SIMULATE_ERROR = false //  true عشان تجرّب شاشة الخطأ

    override fun getDonations(): Flow<List<Donation>> = flow {
        delay(800)
        if (SIMULATE_ERROR) throw IOException("fake network error")
        emit(donations)
    }

    override fun getActiveSponsorship(): Flow<MonthlySponsorship?> = flowOf(sponsorship)
}