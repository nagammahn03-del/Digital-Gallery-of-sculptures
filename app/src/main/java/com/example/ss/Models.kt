package com.example.ss

data class Sculpture(
    val id: String,
    val title: String,
    val description: String,
    val material: String, // Granite, Soapstone, etc.
    val imageUrl: String,
    val timeline: List<TimelineEvent>,
    val heritageStory: String,
    val artisan: Artisan,
    val certificateId: String,
    val additionalImages: List<String> = emptyList()
)

data class Artisan(
    val name: String,
    val bio: String,
    val profileImage: String,
    val location: String, // e.g., Shivarapatna
    val whatsapp: String,
    val yearsOfExperience: Int
)

data class TimelineEvent(
    val stage: String,
    val description: String,
    val imageUrl: String
)
