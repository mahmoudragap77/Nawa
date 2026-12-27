package com.nawa.nawa.data

val defaultAmounts = listOf(100, 200, 300, 500)
const val DEFAULT_AMOUNT = 200

val featuredAmounts = listOf(20, 50, 100, 200)
const val FEATURED_DEFAULT_AMOUNT = 50
const val ZAKAT_CALCULATOR_ID = 8
val donationAmounts = listOf(20, 50, 100, 200, 500)

const val WALLET_NUMBER = "01000000000"
val projects = listOf(
    Project(
        id = "0",
        title = "كفالة الأيتام",
        description = "كفالة مادية ومعنوية للأيتام",
        type = ProjectType.Monthly,
        categoryId = 1,
        tagline = "كن سندًا ليتيم… وجاور النبي ﷺ في الجنة",

        ),
    Project(
        id = "1",
        title = "شنطة الإطعام",
        description = "أصناف متنوعة من الطعام الجاف",
        type = ProjectType.Monthly,
        categoryId = 2,
        tagline = "لا أحد ينام جائعًا",
    ),
    Project(
        id = "2",
        title = "بطانية الشتاء",
        description = "تدفئة الأسر المحتاجة مع دخول الشتاء",
        type = ProjectType.Seasonal,
        categoryId = 5,
        raised = 2000,
        goal = 5000,
        endDate = "20/01/2027",
        tagline = "دفء بطانية… يحمي أسرة من برد الشتاء",
    ),
    Project(
        id = "3",
        title = "كارت المرضى الشهري",
        description = "مبلغ شهري حسب حالة المريض",
        type = ProjectType.Monthly,
        categoryId = 3,
    ),
    Project(
        id = "4",
        title = "مستشفى خيري متكامل",
        description = "مستشفى خيري متكامل",
        type = ProjectType.FundingGoal,
        categoryId = 3,
        raised = 2000,
        goal = 50000,
    ),
    Project(
        id = "5",
        title = "مستشفى خيري متكامل",
        description = "مستشفى خيري متكامل",
        type = ProjectType.FundingGoal,
        categoryId = 3,
        raised = 20000,
        goal = 5000,
    ),
    Project(
        id = "6",
        title = "حلقات تحفيظ القرآن",
        description = "دعم معلمي ودارسي القرآن الكريم في الحلقات",
        type = ProjectType.Monthly,
        categoryId = 4,
        tagline = "خيركم من تعلّم القرآن وعلّمه",
    ),
    Project(
        id = "7",
        title = "تجهيز العرائس",
        description = "تجهيز بيت الفتيات اليتيمات والمحتاجات",
        type = ProjectType.FundingGoal,
        categoryId = 6,
        raised = 12000,
        goal = 30000,
    ),
    Project(
        id = "8",
        title = "وقف بئر مياه",
        description = "بئر مياه صالحة للشرب لقرية محتاجة",
        type = ProjectType.FundingGoal,
        categoryId = 7,
        raised = 8000,
        goal = 25000,
        tagline = "صدقة جارية… ينتفع بها الناس لسنين",
    ),
)