package com.example.hanyucard.util

enum class PinyinTone {
    TONE_1, // Đỏ
    TONE_2, // Xanh lá
    TONE_3, // Xanh dương
    TONE_4, // Tím
    NEUTRAL
}

data class PinyinSegment(
    val text: String,
    val tone: PinyinTone
)

object PinyinTones {
    private const val T1 = "āēīōūǖĀĒĪŌŪǕ"
    private const val T2 = "áéíóúǘÁÉÍÓÚǗ"
    private const val T3 = "ǎěǐǒǔǚǍĚǏǑǓǙ"
    private const val T4 = "àèìòùǜÀÈÌÒÙǛ"

    private val splitRegex = Regex(
        """(?:zh|ch|sh|[bpmfdtnlgkhjqxrzcsyw])?[a-zA-ZüÜāáǎàēéěèīíǐìōóǒòūúǔùǖǘǚǜĀÁǍÀĒÉĚÈĪÍǏÌŌÓǑÒŪÚǓÙǕǗǙǛ]+?(?:ng|n|r(?![a-zA-Zāáǎàēéěèīíǐìōóǒòūúǔùǖǘǚǜ]))?(?=(?:zh|ch|sh|[bpmfdtnlgkhjqxrzcsyw])|$)"""
    )
    private val tokenRegex = Regex("""(\s+|[.,!?;:'"’、。！？，]+)""")

    fun detectTone(syllable: String): PinyinTone {
        for (ch in syllable) {
            when (ch) {
                in T1 -> return PinyinTone.TONE_1
                in T2 -> return PinyinTone.TONE_2
                in T3 -> return PinyinTone.TONE_3
                in T4 -> return PinyinTone.TONE_4
            }
        }
        return PinyinTone.NEUTRAL
    }

    fun parse(pinyin: String): List<PinyinSegment> {
        val result = mutableListOf<PinyinSegment>()
        var cursor = 0
        for (match in tokenRegex.findAll(pinyin)) {
            if (match.range.first > cursor) {
                appendWord(pinyin.substring(cursor, match.range.first), result)
            }
            result.add(PinyinSegment(match.value, PinyinTone.NEUTRAL))
            cursor = match.range.last + 1
        }
        if (cursor < pinyin.length) {
            appendWord(pinyin.substring(cursor), result)
        }
        return result
    }

    private fun appendWord(word: String, out: MutableList<PinyinSegment>) {
        val parts = splitRegex.findAll(word).map { it.value }.toList()
        if (parts.size > 1) {
            parts.forEach { out.add(PinyinSegment(it, detectTone(it))) }
        } else {
            out.add(PinyinSegment(word, detectTone(word)))
        }
    }
}
