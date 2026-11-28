package com.sabry.quiz

data class Question(val text: String, val options: List<String>, val correctIndex: Int)

data class QuizState(val currentQuestionIndex: Int, val score: Int, val timeLeft: Int, val isFinished: Boolean)

val Questions: List<Question> = listOf(
    Question("ما هي عاصمة مصر؟", listOf("القاهرة", "الإسكندرية", "أسوان", "الأقصر"), 0),
    Question("ما هو أكبر كوكب في المجموعة الشمسية؟", listOf("المشتري", "زحل", "أورانوس", "نبتون"), 0),
    Question("كم عدد ألوان قوس قزح؟", listOf("7", "5", "6", "8"), 0),
    Question("ما هو العنصر الكيميائي الذي رمزه O؟", listOf("الأكسجين", "الذهب", "الفضة", "الحديد"), 0),
    Question("في أي قارة تقع مصر؟", listOf("أفريقيا", "آسيا", "أوروبا", "أمريكا الجنوبية"), 0),
    Question("ما هي أطول نهر في العالم؟", listOf("النيل", "الأمازون", "المسيسيبي", "اليانغتسي"), 0),
    Question("ما هو الحيوان الذي يُلقب بسفينة الصحراء؟", listOf("الجمل", "الحصان", "الفيل", "الأسد"), 0),
    Question("كم عدد أيام السنة الكبيسة؟", listOf("366", "365", "364", "360"), 0),
    Question("ما هي العملة المستخدمة في المملكة العربية السعودية؟", listOf("الريال", "الدرهم", "الدينار", "الجنيه"), 0),
    Question("ما هو الغاز الذي تتنفسه البشر؟", listOf("الأكسجين", "النيتروجين", "الهيدروجين", "ثاني أكسيد الكربون"), 0)
)
