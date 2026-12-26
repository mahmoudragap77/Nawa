package com.nawa.nawa.data


import androidx.annotation.StringRes
import com.nawa.nawa.R

enum class ProjectType(@StringRes val badge: Int) {
    Monthly(R.string.monthly),
    Seasonal(R.string.season),
    FundingGoal(R.string.goal),
}
