package com.nawa.nawa.data

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.nawa.nawa.R

data class AboutGoal(
    @DrawableRes val icon: Int,
    @StringRes val text: Int,

    )

data class AboutInfo(
    @DrawableRes val logo: Int,
    @StringRes val name: Int,
    @StringRes val location: Int,
    @StringRes val registrationTitle: Int,
    @StringRes val registrationNumber: Int,
    @StringRes val aboutUs: Int,
    val goals: List<AboutGoal>,
    @StringRes val address: Int,
    val phone: String,
    val whatsApp: String,
)

val aboutInfo = AboutInfo(
    logo = R.drawable.nawa_logo_on_dark,
    name = R.string.charity_name,
    location = R.string.charity_location,
    registrationTitle = R.string.org_registered_title,
    registrationNumber = R.string.org_registration_number,
    aboutUs = R.string.about_us_body,
    goals = listOf(
        AboutGoal(R.drawable.health, R.string.about_goal_hospital),
        AboutGoal(R.drawable.book, R.string.about_goal_quran_school),
        AboutGoal(R.drawable.waqf, R.string.about_goal_waqf),
    ),
    address = R.string.org_address,
    phone = "0100000000",
    whatsApp = "20100000000",
)