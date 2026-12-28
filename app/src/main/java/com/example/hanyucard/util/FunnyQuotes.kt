package com.example.hanyucard.util

import com.example.hanyucard.model.MascotMood

object FunnyQuotes {
    val correct = listOf(
        "Đỉnh nóc kịch trần! 👑 Học thế này người yêu cũ cũng phải quay lại hỏi bí quyết!",
        "Quá nét luôn! 🧠 Bào Bào xin phép quỳ gối bái phục!",
        "Trí nhớ xịn như RAM 64GB! ⚡ Cày tiếp lên Cao thủ HSK3 🐉 thôi!"
    )

    val combo = listOf(
        "Cháy khét lẹt! 🔥 Combo {combo} liên tiếp (x{mult})! Nhận +{xp} EXP 💥!",
        "Ai cản nổi bạn nữa! 👑 Combo {combo} (x{mult}) — +{xp} EXP vào ví ngay!"
    )

    val wrong = listOf(
        "Ôi dồi ôi sai nhẹ thôi, đừng buồn! 😅 Hán tự hơi lươn lẹo tý chứ não bạn vẫn ngon lắm!",
        "Học sai mới nhớ lâu, chứ đúng hết thì thiên tài rồi còn gì! Lại nào! 🔥",
        "Não đang tạm load 2G xíu thôi! 😂 Hít sâu rồi quất lại câu sau nha! 💪"
    )

    val timeout = listOf(
        "Hết giờ rồi bạn ơi! ⏱️ Lướt nhanh tay như săn sale đi nào! 😂",
        "Chậm mất nửa nhịp thôi! 😅 Câu sau phản xạ thần tốc nha! 🔥"
    )

    val sleepy = listOf(
        "Ê! Bào Bào đói chữ lắm rồi, vào lật vài thẻ cứu cái streak đi bạn ơi! 🚨🐼",
        "Lướt TikTok 1 tiếng không mỏi, học tiếng Trung 3 phút thì kêu mệt hả? Vào ôn nhanh nào! 😂"
    )

    val highStreak = listOf(
        "Cháy quá! 🔥 Chăm thế này sớm muộn gì cũng xem phim Trung Quốc không cần Vietsub!"
    )

    val reviewed = listOf(
        "Hôm nay ngoan rồi đó! ✨ Làm thêm vài thẻ kiếm EXP nuôi Bào Bào béo mũm mĩm nhé! 🎋"
    )

    fun moodEmoji(mood: MascotMood): String = when (mood) {
        MascotMood.HAPPY -> "🥳✨"
        MascotMood.CHEERING -> "🤭💪"
        MascotMood.SLEEPY -> "😴⏰"
        MascotMood.NEUTRAL -> "🐼🎋"
    }

    fun homeMessage(mood: MascotMood, streak: Int): String = when {
        mood == MascotMood.SLEEPY -> sleepy[streak.coerceAtLeast(0) % sleepy.size]
        streak >= 3 -> highStreak.first()
        else -> reviewed.first()
    }

    fun randomCorrect(): String = correct.random()
    fun randomWrong(): String = wrong.random()
    fun randomTimeout(): String = timeout.random()
    fun randomCombo(comboCount: Int, mult: Int, xp: Int): String = combo.random()
        .replace("{combo}", comboCount.toString())
        .replace("{mult}", mult.toString())
        .replace("{xp}", xp.toString())
}
