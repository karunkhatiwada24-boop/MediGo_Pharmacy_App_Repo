package com.example.medigo_project.data.repository

import com.example.medigo_project.data.model.Category
import com.example.medigo_project.data.model.Medicine

object SampleData {
    val categories = listOf(
        Category(id = "1", name = "Pain Relief", iconName = "healing"),
        Category(id = "2", name = "Antibiotics", iconName = "medication"),
        Category(id = "3", name = "Vitamins & Supplements", iconName = "science"),
        Category(id = "4", name = "First Aid", iconName = "local_pharmacy"),
        Category(id = "5", name = "Cold & Flu", iconName = "thermostat"),
        Category(id = "6", name = "Personal Care", iconName = "clean_hands")
    )

    val medicines = listOf(
        Medicine(
            id = "med_01",
            name = "Paracetamol 500mg",
            genericName = "Acetaminophen",
            category = "Pain Relief",
            price = 60.0,
            discountPrice = 45.0,
            imageUrl = "https://images.unsplash.com/photo-1584308666744-24d5c474f2ae?w=500&q=80",
            description = "Fast-acting pain and fever relief tablets. Effective for headaches, toothaches, and body aches.",
            dosage = "1-2 tablets every 4-6 hours as needed",
            manufacturer = "MediCare Pharma",
            isPrescriptionRequired = false,
            stock = 120,
            rating = 4.8
        ),
        Medicine(
            id = "med_02",
            name = "Amoxicillin 250mg",
            genericName = "Amoxicillin Trihydrate",
            category = "Antibiotics",
            price = 180.0,
            discountPrice = 150.0,
            imageUrl = "https://images.unsplash.com/photo-1550572017-edf7b4478174?w=500&q=80",
            description = "Broad-spectrum penicillin antibiotic used to treat various bacterial infections.",
            dosage = "Take 1 capsule 3 times daily after meals",
            manufacturer = "Global Health Labs",
            isPrescriptionRequired = true,
            stock = 45,
            rating = 4.6
        ),
        Medicine(
            id = "med_03",
            name = "Vitamin C 1000mg Effervescent",
            genericName = "Ascorbic Acid",
            category = "Vitamins & Supplements",
            price = 250.0,
            discountPrice = null,
            imageUrl = "https://images.unsplash.com/photo-1577401239170-897942555fb3?w=500&q=80",
            description = "High potency Vitamin C supplement for immune system support. Dissolves quickly in water.",
            dosage = "Dissolve 1 tablet in 200ml water daily",
            manufacturer = "NutriVital Life",
            isPrescriptionRequired = false,
            stock = 85,
            rating = 4.9
        ),
        Medicine(
            id = "med_04",
            name = "Ibuprofen 400mg Softgels",
            genericName = "Ibuprofen",
            category = "Pain Relief",
            price = 95.0,
            discountPrice = 80.0,
            imageUrl = "https://images.unsplash.com/photo-1471864190281-a93a3070b6de?w=500&q=80",
            description = "Non-steroidal anti-inflammatory drug (NSAID) for fast muscle pain, joint stiffness, and fever reduction.",
            dosage = "1 softgel every 8 hours with food",
            manufacturer = "MediCare Pharma",
            isPrescriptionRequired = false,
            stock = 90,
            rating = 4.7
        ),
        Medicine(
            id = "med_05",
            name = "Antiseptic Wound Cream",
            genericName = "Chlorhexidine & Cetrimide",
            category = "First Aid",
            price = 120.0,
            discountPrice = null,
            imageUrl = "https://images.unsplash.com/photo-1583947215259-38e31be8751f?w=500&q=80",
            description = "Soothing antiseptic cream for minor cuts, burns, scrapes, and insect bites.",
            dosage = "Apply thinly to affected area 2-3 times daily",
            manufacturer = "SafeCure Health",
            isPrescriptionRequired = false,
            stock = 60,
            rating = 4.5
        ),
        Medicine(
            id = "med_06",
            name = "Cough & Cold Relief Syrup 100ml",
            genericName = "Dextromethorphan + Guaifenesin",
            category = "Cold & Flu",
            price = 140.0,
            discountPrice = 125.0,
            imageUrl = "https://images.unsplash.com/photo-1584017911766-d451b3d0e843?w=500&q=80",
            description = "Multi-symptom relief formula for dry cough, chest congestion, and sore throat.",
            dosage = "10ml every 4 hours for adults",
            manufacturer = "BreatheEasy Labs",
            isPrescriptionRequired = false,
            stock = 40,
            rating = 4.4
        )
    )
}
