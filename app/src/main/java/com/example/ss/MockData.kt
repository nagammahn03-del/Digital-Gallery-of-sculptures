package com.example.ss

object MockData {
    val sculptures = listOf(
        Sculpture(
            id = "1",
            title = "Hampi Stone Chariot",
            description = "A stunning 16th-century stone chariot dedicated to Garuda, located in the Vittala Temple complex at Hampi. It is a masterpiece of the Vijayanagara Empire.",
            imageUrl = "https://images.unsplash.com/photo-1566121933407-3c7ccdd247be?q=80&w=800",
            timeline = listOf(
                TimelineEvent("Foundations", "Massive granite blocks carved in-situ.", "https://images.unsplash.com/photo-1590059302633-146313b7305d?q=80&w=600"),
                TimelineEvent("Intricacy", "Floral and mythological relief carvings.", "https://images.unsplash.com/photo-1581333100576-b73bbe79c0c9?q=80&w=600")
            ),
            heritageStory = "The chariot is so iconic that it is featured on the back of the Indian 50 rupee note. It is one of the three most famous stone chariots in India.",
            artisanName = "Vijayanagara Masters",
            artisanWhatsApp = "+919876543210",
            additionalImages = listOf("https://images.unsplash.com/photo-1581333100576-b73bbe79c0c9?q=80&w=800")
        ),
        Sculpture(
            id = "2",
            title = "Belur Madanika",
            description = "A bracket figure (Shilabalika) from the Chennakeshava Temple, Belur. These figures represent the ideal feminine beauty in Hoysala art.",
            imageUrl = "https://images.unsplash.com/photo-1548013146-72479768b921?q=80&w=800",
            timeline = listOf(
                TimelineEvent("Chiseling", "Micro-carvings in fine soapstone.", "https://images.unsplash.com/photo-1513364776144-60967b0f800f?q=80&w=600"),
                TimelineEvent("Finish", "Lathe-turned pillars and polished surfaces.", "https://images.unsplash.com/photo-1459411552884-841db9b3cc2a?q=80&w=600")
            ),
            heritageStory = "Built in 1117 AD, the temple took 103 years to complete and is a UNESCO World Heritage nominee.",
            artisanName = "Master Jakanachari",
            artisanWhatsApp = "+919876543211",
            additionalImages = listOf("https://images.unsplash.com/photo-1548013146-72479768b921?q=80&w=800")
        ),
        Sculpture(
            id = "3",
            title = "Gommateshwara Monolith",
            description = "Standing at 57 feet, this is the world's largest free-standing monolithic statue. It was carved from a single granite block.",
            imageUrl = "https://images.unsplash.com/photo-1506461883276-594a12b11cf3?q=80&w=800",
            timeline = listOf(
                TimelineEvent("Shaping", "Top-down carving of the mountain peak.", "https://images.unsplash.com/photo-1590059302633-146313b7305d?q=80&w=600"),
                TimelineEvent("Anointment", "Preparation for the Mahamastakabhisheka.", "https://images.unsplash.com/photo-1506461883276-594a12b11cf3?q=80&w=600")
            ),
            heritageStory = "Commissioned by Chavundaraya in 981 AD, it symbolizes the ultimate state of meditation and peace.",
            artisanName = "Ganga Dynasty Sculptors",
            artisanWhatsApp = "+919876543212",
            additionalImages = listOf("https://images.unsplash.com/photo-1506461883276-594a12b11cf3?q=80&w=800")
        )
    )
}
