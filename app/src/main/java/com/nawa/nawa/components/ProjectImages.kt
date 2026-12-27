package com.nawa.nawa.components

import androidx.annotation.DrawableRes
import com.nawa.nawa.R

@DrawableRes
fun projectImageRes(imageKey: String?): Int = when (imageKey) {
    "daily_meals" -> R.drawable.project_daily_meals_1
    "family_sponsorship" -> R.drawable.project_family_sponsorship_1
    "food_baskets" -> R.drawable.project_food_baskets_1
    "home_repair" -> R.drawable.project_home_repair_1
    "medical_operations" -> R.drawable.project_medical_operations_1
    "quran_circles" -> R.drawable.project_quran_circles_1
    "quran_printing" -> R.drawable.project_quran_printing_1
    "ramadan_iftar" -> R.drawable.project_ramadan_iftar_1
    "student_sponsorship" -> R.drawable.project_student_sponsorship_1
    "water_well" -> R.drawable.project_water_well_1
    else -> R.drawable.project_food_baskets_1   // الصورة الافتراضية
}