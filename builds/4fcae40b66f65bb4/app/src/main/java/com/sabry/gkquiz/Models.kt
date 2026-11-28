package com.sabry.gkquiz

import androidx.compose.runtime.Composable

data class Question(val text: String, val options: List<String>, val answer: Int)
data class QuizResult(val score: Int, val total: Int, val date: String)

val Questions: List<Question> = listOf(
    Question("ما هي عاصمة مصر؟", listOf("القاهرة", "الإسكندرية", "أسوان", "بورسعيد"), 0),
    Question("كم عدد قارات العالم؟", listOf("5", "6", "7", "8"), 2),
    Question("ما هو أكبر كوكب في المجموعة الشمسية؟", listOf("المريخ", "زحل", "المشتري", "الأرض"), 2),
    Question("من هو مؤلف رواية 'البؤساء'؟", listOf("فيكتور هوجو", "شارلو بروك", "أمبر غونزاليس", "مارك توين"), 0),
    Question("ما هي اللغة الأكثر تحدثاً في العالم من حيث عدد المتحدثين الأصليين؟", listOf("الإنجليزية", "الصينية (الماندرين)", "الإسبانية", "الهندية"), 1),
    Question("كم عدد ألوان قوس قزح؟", listOf("5", "6", "7", "8"), 2),
    Question("ما هو الحيوان الأسرع على وجه الأرض؟", listOf("الأسد", "الفهد", "النمر", "الحصان"), 1),
    Question("في أي سنة هبط الإنسان على القمر لأول مرة؟", listOf("1965", "1969", "1972", "1959"), 1),
    Question("ما هي أكبر دولة في العالم من حيث المساحة؟", listOf("كندا", "الصين", "الولايات المتحدة", "روسيا"), 3),
    Question("ما هو العنصر الكيميائي الذي رمزه 'O'؟", listOf("الأكسجين", "الذهب", "الفضة", "الحديد"), 0)
)

val BestScoreKey = "best_score"
val TotalQuizzesKey = "total_quizzes"
