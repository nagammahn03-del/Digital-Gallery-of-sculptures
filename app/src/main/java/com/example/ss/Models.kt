package com.example.ss

data class Sculpture(
    val id: String,
    val title: String,
    val description: String,
    val imageUrl: String,
    val timeline: List<TimelineEvent>,
    val heritageStory: String,
    val artisanName: String,
    val artisanWhatsApp: String,
    val additionalImages: List<String> = emptyList()
)

data class TimelineEvent(
    val stage: String,
    val description: String,
    val imageUrl: String
)
