package com.example.myapplication.data.local

import com.example.myapplication.R
import com.example.myapplication.data.ReviewInfo

object LocalReviewsProvider {

    // Avatares de ejemplo con Picsum (semillas distintas para no repetir imagen)
    private val u1 = "https://picsum.photos/seed/u1/200/200"
    private val u2 = "https://picsum.photos/seed/u2/200/200"
    private val u3 = "https://picsum.photos/seed/u3/200/200"
    private val u4 = "https://picsum.photos/seed/u4/200/200"
    private val u5 = "https://picsum.photos/seed/u5/200/200"
    private val u6 = "https://picsum.photos/seed/u6/200/200"

    val reviews = listOf(
        ReviewInfo(
            id = 1,
            userImageUrl = u1,
            placeImageUrl = LocalGastroBarProvider.gastroBars.first { it.id == 1 }.imageUrl,
            name = "Ana Torres",
            placeName = LocalGastroBarProvider.gastroBars.first { it.id == 1 }.name,
            reviewText = "Excelente ambiente nocturno, cócteles creativos y buena música en vivo.",
            likes = 150,
            comments = 38,
            gastroBarId = 1
        ),
        ReviewInfo(
            id = 2,
            userImageUrl = u2,
            placeImageUrl = LocalGastroBarProvider.gastroBars.first { it.id == 2 }.imageUrl,
            name = "Carlos Perez",
            placeName = LocalGastroBarProvider.gastroBars.first { it.id == 2 }.name,
            reviewText = "La decoración es increíble y las tapas son de otro nivel. Ideal para salir con amigos.",
            likes = 198,
            comments = 54,
            gastroBarId = 2
        ),
        ReviewInfo(
            id = 3,
            userImageUrl = u3,
            placeImageUrl = LocalGastroBarProvider.gastroBars.first { it.id == 3 }.imageUrl,
            name = "Laura Gómez",
            placeName = LocalGastroBarProvider.gastroBars.first { it.id == 3 }.name,
            reviewText = "Amplia variedad de cervezas artesanales y un menú que combina sabores únicos.",
            likes = 175,
            comments = 42,
            gastroBarId = 3
        ),
        ReviewInfo(
            id = 4,
            userImageUrl = u4,
            placeImageUrl = LocalGastroBarProvider.gastroBars.first { it.id == 4 }.imageUrl,
            name = "Luis Hernández",
            placeName = LocalGastroBarProvider.gastroBars.first { it.id == 4 }.name,
            reviewText = "La pista de baile es enorme y el DJ mantiene la energía toda la noche.",
            likes = 320,
            comments = 89,
            gastroBarId = 4
        ),
        ReviewInfo(
            id = 5,
            userImageUrl = u5,
            placeImageUrl = LocalGastroBarProvider.gastroBars.first { it.id == 5 }.imageUrl,
            name = "Sofía Vargas",
            placeName = LocalGastroBarProvider.gastroBars.first { it.id == 5 }.name,
            reviewText = "Ambiente elegante, cocteles premium y atención de primera.",
            likes = 210,
            comments = 60,
            gastroBarId = 5
        ),
        ReviewInfo(
            id = 6,
            userImageUrl = u6,
            placeImageUrl = LocalGastroBarProvider.gastroBars.first { it.id == 6 }.imageUrl,
            name = "Javier Moreno",
            placeName = LocalGastroBarProvider.gastroBars.first { it.id == 6 }.name,
            reviewText = "Luces espectaculares, sonido envolvente y un público que nunca para de bailar.",
            likes = 285,
            comments = 77,
            gastroBarId = 6
        )
    )
}
