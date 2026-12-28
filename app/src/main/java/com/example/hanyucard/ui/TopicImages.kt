package com.example.hanyucard.ui

import com.example.hanyucard.R
import com.example.hanyucard.model.TopicId

fun getTopicImage(topicId: TopicId): Int = when (topicId) {
    TopicId.GREETINGS -> R.drawable.topic_greeting
    TopicId.NUMBERS -> R.drawable.topic_numbers
    TopicId.SHOPPING -> R.drawable.topic_shopping
    TopicId.DINING -> R.drawable.topic_food
    TopicId.DAILY_LIFE -> R.drawable.topic_family
    TopicId.TRAVEL -> R.drawable.topic_travel
}