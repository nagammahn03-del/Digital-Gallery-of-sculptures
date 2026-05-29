package com.example.ss

object MockData {
    val artisans = listOf(
        Artisan(
            name = "Master Shilpi Somachari",
            bio = "A 5th generation sculptor from Shivarapatna specializing in Dravidian temple architecture and intricate soapstone carvings.",
            profileImage = "https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?q=80&w=400",
            location = "Shivarapatna, Kolar",
            whatsapp = "+919845012345",
            yearsOfExperience = 35
        ),
        Artisan(
            name = "Artisan Ravi Kumar",
            bio = "Expert in granite monoliths and modern abstract stone art. Carrying forward the legacy of Kolar's stone craft.",
            profileImage = "https://images.unsplash.com/photo-1500648767791-00dcc994a43e?q=80&w=400",
            location = "Shivarapatna, Kolar",
            whatsapp = "+919845012346",
            yearsOfExperience = 15
        )
    )

    val sculptures = listOf(
        Sculpture(
            id = "SHI-001",
            title = "Dhyana Buddha Monolith",
            description = "A serene Buddha in meditative posture, hand-carved from a single block of Shivarapatna black granite.",
            material = "Black Granite",
            imageUrl = "https://images.unsplash.com/photo-1542332213-9b5a5a3fad35?q=80&w=800",
            timeline = listOf(
                TimelineEvent("Block Selection", "Choosing zero-crack granite.", "https://images.unsplash.com/photo-1590059302633-146313b7305d?q=80&w=600")
            ),
            heritageStory = "Traditional Shilpa Shastra proportions.",
            artisan = artisans[0],
            certificateId = "CERT-2024-001"
        ),
        Sculpture(
            id = "SHI-002",
            title = "Intricate Madanika",
            description = "Detailed soapstone carving inspired by Belur temple style.",
            material = "Fine Soapstone",
            imageUrl = "https://images.unsplash.com/photo-1628153303102-472e811ca3c4?q=80&w=800",
            timeline = listOf(
                TimelineEvent("Chiseling", "Micro-chisels for jewelry.", "https://images.unsplash.com/photo-1518391846015-55a9cb0bb4ad?q=80&w=600")
            ),
            heritageStory = "Unique 'Krishna Shile' stone.",
            artisan = artisans[0],
            certificateId = "CERT-2024-002"
        ),
        Sculpture(
            id = "SHI-003",
            title = "Nandi Bull",
            description = "Classic Nandi sculpture in sitting posture, carved from grey granite.",
            material = "Grey Granite",
            imageUrl = "https://images.unsplash.com/photo-1582510003544-4d00b7f74220?q=80&w=800",
            timeline = listOf(),
            heritageStory = "Symbol of strength and devotion.",
            artisan = artisans[1],
            certificateId = "CERT-2024-003"
        ),
        Sculpture(
            id = "SHI-004",
            title = "Ganesha Monolith",
            description = "Vibrant Ganesha carving with intricate trunk details.",
            material = "Red Sandstone",
            imageUrl = "https://images.unsplash.com/photo-1567591974574-e852631b18db?q=80&w=800",
            timeline = listOf(),
            heritageStory = "The remover of obstacles.",
            artisan = artisans[0],
            certificateId = "CERT-2024-004"
        ),
        Sculpture(
            id = "SHI-005",
            title = "Temple Pillar",
            description = "A miniature replica of a Hoysala dynasty temple pillar.",
            material = "Soapstone",
            imageUrl = "https://images.unsplash.com/photo-1614527151044-8c865121b64e?q=80&w=800",
            timeline = listOf(),
            heritageStory = "Architectural marvel of Shivarapatna.",
            artisan = artisans[1],
            certificateId = "CERT-2024-005"
        ),
        Sculpture(
            id = "SHI-006",
            title = "Dancing Shiva",
            description = "Nataraja in his cosmic dance pose.",
            material = "Bronze-finished Stone",
            imageUrl = "https://images.unsplash.com/photo-1510797215324-95aa89f43c33?q=80&w=800",
            timeline = listOf(),
            heritageStory = "The rhythm of the universe.",
            artisan = artisans[0],
            certificateId = "CERT-2024-006"
        ),
        Sculpture(
            id = "SHI-007",
            title = "Lotus Pedestal",
            description = "A decorative lotus base for sacred idols.",
            material = "White Marble",
            imageUrl = "https://images.unsplash.com/photo-1542332213-9b5a5a3fad35?q=80&w=800",
            timeline = listOf(),
            heritageStory = "Purity and enlightenment.",
            artisan = artisans[1],
            certificateId = "CERT-2024-007"
        ),
        Sculpture(
            id = "SHI-008",
            title = "Hero Stone (Veeragallu)",
            description = "Commemorative stone for a village warrior.",
            material = "Rough Granite",
            imageUrl = "https://images.unsplash.com/photo-1590059302633-146313b7305d?q=80&w=800",
            timeline = listOf(),
            heritageStory = "Ancient storytelling through stone.",
            artisan = artisans[0],
            certificateId = "CERT-2024-008"
        ),
        Sculpture(
            id = "SHI-009",
            title = "Abstract Form",
            description = "A modern interpretation of stone fluidity.",
            material = "Quartzite",
            imageUrl = "https://images.unsplash.com/photo-1589939705384-5185137a7f0f?q=80&w=800",
            timeline = listOf(),
            heritageStory = "Modernity meeting tradition.",
            artisan = artisans[1],
            certificateId = "CERT-2024-009"
        ),
        Sculpture(
            id = "SHI-010",
            title = "Guardian Lion",
            description = "Yali figure used for temple entrances.",
            material = "Dark Granite",
            imageUrl = "https://images.unsplash.com/photo-1581333100576-b73bbe79c0c9?q=80&w=800",
            timeline = listOf(),
            heritageStory = "Protection and royal power.",
            artisan = artisans[0],
            certificateId = "CERT-2024-010"
        )
    )
}
