package com.example.hanyucard.model

enum class TopicId(
    val titleVi: String,
    val subtitleHanzi: String,
    val descriptionVi: String,
    val accentHex: Long
) {
    GREETINGS("Chào hỏi", "问候", "Câu giao tiếp lịch sự hằng ngày", 0xFFC44133),
    NUMBERS("Số đếm", "数字", "Số cơ bản, đơn vị trăm nghìn", 0xFFB87A14),
    SHOPPING("Mua sắm", "购物", "Hỏi giá, mặc cả và thanh toán", 0xFF1F7A5C),
    DINING("Ăn uống", "饮食", "Gọi món, đồ uống và hương vị", 0xFFA84E24),
    DAILY_LIFE("Sinh hoạt", "日常", "Thời gian, hoạt động thường ngày", 0xFF365D7D),
    TRAVEL("Du lịch & Giao thông", "出行", "Hỏi đường, phương tiện và khách sạn", 0xFF6E456B)
}

enum class MascotMood {
    SLEEPY,
    NEUTRAL,
    HAPPY,
    CHEERING
}

data class VocabWord(
    val id: String,
    val topicId: TopicId,
    val hanzi: String,
    val pinyin: String,
    val meaningVi: String,
    val exampleHanzi: String,
    val examplePinyin: String,
    val exampleVi: String,
    val isCustom: Boolean = false
)

sealed class StudySource {
    data class Topic(val topicId: TopicId) : StudySource()
    data object Favorites : StudySource()
    data object Unlearned : StudySource()
    data object All : StudySource()

    fun label(): String = when (this) {
        is Topic -> topicId.titleVi
        Favorites -> "Từ vựng yêu thích"
        Unlearned -> "Ôn tập từ chưa thuộc"
        All -> "Tất cả từ vựng"
    }
}

data class LevelInfo(
    val name: String,
    val nextLevelXp: Int?,
    val progress: Float
)

data class AppProgressState(
    val xp: Int = 0,
    val streak: Int = 0,
    val lastStudyDate: String = "",
    val reviewedToday: Boolean = false,
    val masteredIds: Set<String> = emptySet(),
    val favoriteIds: Set<String> = emptySet(),
    val customWords: List<VocabWord> = emptyList(),
    val darkMode: Boolean = false
)

fun computeLevel(xp: Int): LevelInfo {
    val tiers = listOf(
        "Tân thủ HSK1 🌱" to 0,
        "Học viên HSK2 ⚔️" to 150,
        "Cao thủ HSK3 🐉" to 400
    )
    val safeXp = xp.coerceAtLeast(0)
    val idx = tiers.indexOfLast { safeXp >= it.second }.coerceAtLeast(0)
    val current = tiers[idx]
    val next = tiers.getOrNull(idx + 1) ?: return LevelInfo(current.first, null, 1f)
    val span = (next.second - current.second).coerceAtLeast(1)
    return LevelInfo(
        name = current.first,
        nextLevelXp = next.second,
        progress = ((safeXp - current.second).toFloat() / span).coerceIn(0f, 1f)
    )
}

fun getComboMultiplier(combo: Int): Int = when {
    combo >= 5 -> 3
    combo >= 3 -> 2
    else -> 1
}
