package com.example.unimypet.data

import com.example.unimypet.R

/**
 * Datos de ejemplo para la tienda de mascotas UnimyPet.
 * En una aplicación real, estos datos vendrían de una API o base de datos.
 */
object SampleData {

    /**
     * Lista de productos disponibles en la tienda.
     * Incluye alimentos, juguetes, accesorios e higiene.
     */
    val products = listOf(
        Product(
            id = 1,
            name = "Alimento Premium para Perros",
            description = "Alimento balanceado de alta calidad para perros adultos. " +
                    "Contiene proteínas de pollo real, vitaminas esenciales y minerales " +
                    "para mantener a tu perro saludable y con energía. " +
                    "Fórmula libre de colorantes artificiales.",
            price = 45.99,
            category = ProductCategory.FOOD,
            imageResId = 0
        ),
        Product(
            id = 2,
            name = "Alimento Gourmet para Gatos",
            description = "Comida húmeda gourmet para gatos exigentes. " +
                    "Preparada con salmón fresco y verduras naturales. " +
                    "Rica en taurina y omega-3 para un pelaje brillante " +
                    "y una salud cardiovascular óptima.",
            price = 38.50,
            category = ProductCategory.FOOD
        ),
        Product(
            id = 3,
            name = "Pelota Interactiva con Sonido",
            description = "Pelota resistente con sonido integrado que estimula " +
                    "el instinto de juego de tu mascota. Fabricada con material " +
                    "no tóxico y resistente a mordeduras. Ideal para perros " +
                    "de todos los tamaños.",
            price = 12.99,
            category = ProductCategory.TOYS
        ),
        Product(
            id = 4,
            name = "Ratón de Peluche con Catnip",
            description = "Juguete de ratón suave relleno de catnip orgánico. " +
                    "Despierta el instinto cazador de tu gato y lo mantiene " +
                    "activo y entretenido durante horas. Lavable en máquina.",
            price = 8.99,
            category = ProductCategory.TOYS
        ),
        Product(
            id = 5,
            name = "Cama Ortopédica Deluxe",
            description = "Cama con espuma viscoelástica de alta densidad, " +
                    "diseñada para brindar soporte óptimo a las articulaciones. " +
                    "Funda removible y lavable. Ideal para mascotas mayores " +
                    "o con problemas articulares.",
            price = 79.99,
            category = ProductCategory.ACCESSORIES
        ),
        Product(
            id = 6,
            name = "Collar LED Recargable",
            description = "Collar con luz LED de alta visibilidad para paseos " +
                    "nocturnos seguros. Batería recargable por USB con 8 horas " +
                    "de autonomía. Disponible en 3 modos de iluminación: fijo, " +
                    "intermitente lento e intermitente rápido.",
            price = 18.50,
            category = ProductCategory.ACCESSORIES
        ),
        Product(
            id = 7,
            name = "Shampoo Natural de Avena",
            description = "Shampoo hipoalergénico formulado con extracto de avena " +
                    "y aloe vera. Ideal para mascotas con piel sensible. " +
                    "Limpia profundamente sin irritar, dejando el pelaje suave, " +
                    "brillante y con un aroma fresco natural.",
            price = 15.75,
            category = ProductCategory.HYGIENE
        ),
        Product(
            id = 8,
            name = "Comedero Inteligente Automático",
            description = "Dispensador automático de alimento con temporizador " +
                    "programable para hasta 4 comidas diarias. Pantalla LCD " +
                    "para configuración fácil. Capacidad de 3 litros. " +
                    "Funciona con pilas o adaptador.",
            price = 54.99,
            category = ProductCategory.ACCESSORIES
        )
    )

    /**
     * Lista de mascotas disponibles para adopción o venta.
     * Incluye perros, gatos, conejos y hámsters.
     */
    val pets = listOf(
        Pet(
            id = 1,
            name = "Max",
            breed = "Golden Retriever",
            age = "2 años",
            description = "Max es un Golden Retriever juguetón y cariñoso. " +
                    "Le encanta correr al aire libre, jugar a buscar pelotas " +
                    "y nadar. Es excelente con niños y otros animales. " +
                    "Está vacunado y desparasitado.",
            type = PetType.DOG,
            hasVideo = true,
            videoResId = R.raw.perrito,
            imageResId = R.drawable.max
        ),
        Pet(
            id = 2,
            name = "Luna",
            breed = "Husky Siberiano",
            age = "1 año",
            description = "Luna es una Husky Siberiana con impresionantes ojos azules. " +
                    "Tiene mucha energía y le encanta explorar. Es inteligente, " +
                    "independiente y muy leal. Necesita ejercicio diario " +
                    "y un espacio amplio.",
            type = PetType.DOG,
            imageResId = R.drawable.luna
        ),
        Pet(
            id = 3,
            name = "Michi",
            breed = "Persa",
            age = "3 años",
            description = "Michi es un gato Persa de pelo largo y carácter tranquilo. " +
                    "Disfruta de las siestas en lugares cálidos y las caricias. " +
                    "Es ideal para apartamentos y familias tranquilas. " +
                    "Pelaje cepillado regularmente.",
            type = PetType.CAT,
            hasVideo = true,
            videoResId = R.raw.perrito,
            imageResId = R.drawable.michi
        ),
        Pet(
            id = 4,
            name = "Simba",
            breed = "Siamés",
            age = "8 meses",
            description = "Simba es un gatito Siamés muy vocal y curioso. " +
                    "Le encanta comunicarse con maullidos y seguir a sus " +
                    "humanos por toda la casa. Es juguetón, inteligente " +
                    "y se lleva bien con otros gatos.",
            type = PetType.CAT
        ),
        Pet(
            id = 5,
            name = "Copito",
            breed = "Conejo Enano Holandés",
            age = "6 meses",
            description = "Copito es un conejo enano blanco con manchas negras. " +
                    "Es dócil, sociable y le encanta ser acariciado. " +
                    "Se alimenta de heno, verduras frescas y pellets. " +
                    "Ideal como primera mascota para niños.",
            type = PetType.RABBIT
        ),
        Pet(
            id = 6,
            name = "Bolita",
            breed = "Hámster Dorado",
            age = "4 meses",
            description = "Bolita es un hámster dorado activo y adorable. " +
                    "Le encanta correr en su rueda y explorar túneles. " +
                    "Es nocturno y muy curioso. Incluye jaula equipada " +
                    "con todos los accesorios necesarios.",
            type = PetType.HAMSTER
        )
    )

    /**
     * Lista de consejos de audio sobre cuidado de mascotas.
     * Cada consejo está asociado a un tipo de mascota y un recurso de audio.
     */
    val audioTips = listOf(
        AudioTip(
            id = 1,
            title = "Cuidados Básicos para Perros",
            description = "Aprende sobre alimentación, ejercicio, vacunas " +
                    "y rutinas de higiene esenciales para mantener " +
                    "a tu perro sano y feliz.",
            petType = PetType.DOG,
            durationText = "3:00",
            audioResId = R.raw.cuidado_perros
        ),
        AudioTip(
            id = 2,
            title = "Alimentación Saludable para Gatos",
            description = "Conoce la dieta ideal para tu gato, incluyendo " +
                    "porciones adecuadas, alimentos prohibidos y " +
                    "la importancia de la hidratación.",
            petType = PetType.CAT,
            durationText = "3:00",
            audioResId = R.raw.cuidado_gatos
        ),
        AudioTip(
            id = 3,
            title = "Cuidado de Aves Domésticas",
            description = "Todo lo que necesitas saber sobre jaulas, " +
                    "alimentación, socialización y salud de aves " +
                    "como periquitos y canarios.",
            petType = PetType.BIRD,
            durationText = "3:00",
            audioResId = R.raw.cuidado_aves
        ),
        AudioTip(
            id = 4,
            title = "Mantenimiento de Acuarios",
            description = "Guía completa sobre filtración, temperatura, " +
                    "alimentación y limpieza de tu acuario para " +
                    "mantener peces sanos y un agua cristalina.",
            petType = PetType.FISH,
            durationText = "3:00",
            audioResId = R.raw.cuidado_peces
        ),
        AudioTip(
            id = 5,
            title = "Primeros Auxilios para Mascotas",
            description = "Aprende técnicas básicas de primeros auxilios " +
                    "para emergencias comunes: heridas, intoxicaciones " +
                    "y golpes de calor.",
            petType = PetType.DOG,
            durationText = "3:00",
            audioResId = R.raw.primeros_auxilios
        )
    )
}
