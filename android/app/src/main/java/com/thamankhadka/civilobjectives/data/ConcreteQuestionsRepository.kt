package com.thamankhadka.civilobjectives.data

import com.thamankhadka.civilobjectives.model.ObjectiveQuestion
import com.thamankhadka.civilobjectives.model.OptionKey

object ConcreteQuestionsRepository {
    val allQuestions: List<ObjectiveQuestion> = listOf(
        ObjectiveQuestion(
            id = 1,
            topic = "Cement & Hydration",
            question = "What is the approximate specific gravity of Ordinary Portland Cement (OPC)?",
            options = mapOf(
                OptionKey.A to "2.15",
                OptionKey.B to "2.65",
                OptionKey.C to "3.15",
                OptionKey.D to "3.50"
            ),
            correctAnswer = OptionKey.C
        ),
        ObjectiveQuestion(
            id = 2,
            topic = "Cement & Hydration",
            question = "Which compound of Portland cement is mainly responsible for early strength development?",
            options = mapOf(
                OptionKey.A to "Dicalcium silicate (C₂S)",
                OptionKey.B to "Tricalcium silicate (C₃S)",
                OptionKey.C to "Tricalcium aluminate (C₃A)",
                OptionKey.D to "Tetracalcium aluminoferrite (C₄AF)"
            ),
            correctAnswer = OptionKey.B
        ),
        ObjectiveQuestion(
            id = 3,
            topic = "Cement & Hydration",
            question = "Which compound of cement contributes mainly to the later strength development?",
            options = mapOf(
                OptionKey.A to "C₃S",
                OptionKey.B to "C₂S",
                OptionKey.C to "C₃A",
                OptionKey.D to "C₄AF"
            ),
            correctAnswer = OptionKey.B
        ),
        ObjectiveQuestion(
            id = 4,
            topic = "Cement & Hydration",
            question = "What is the primary function of gypsum in cement?",
            options = mapOf(
                OptionKey.A to "To increase the strength of cement",
                OptionKey.B to "To accelerate hydration",
                OptionKey.C to "To regulate the setting time of cement",
                OptionKey.D to "To increase the fineness of cement"
            ),
            correctAnswer = OptionKey.C
        ),
        ObjectiveQuestion(
            id = 5,
            topic = "Cement & Hydration",
            question = "Which cement compound is mainly responsible for the initial heat of hydration and rapid reaction?",
            options = mapOf(
                OptionKey.A to "C₂S",
                OptionKey.B to "C₃A",
                OptionKey.C to "C₄AF",
                OptionKey.D to "Free lime"
            ),
            correctAnswer = OptionKey.B
        ),
        ObjectiveQuestion(
            id = 6,
            topic = "Cement & Hydration",
            question = "What is the main purpose of the fineness test of cement?",
            options = mapOf(
                OptionKey.A to "To determine its colour",
                OptionKey.B to "To determine the particle size characteristics",
                OptionKey.C to "To determine its specific gravity",
                OptionKey.D to "To determine its soundness"
            ),
            correctAnswer = OptionKey.B
        ),
        ObjectiveQuestion(
            id = 7,
            topic = "Cement & Hydration",
            question = "Which test is commonly used to determine the consistency of cement paste?",
            options = mapOf(
                OptionKey.A to "Slump test",
                OptionKey.B to "Vicat apparatus test",
                OptionKey.C to "Compression test",
                OptionKey.D to "Le Chatelier test"
            ),
            correctAnswer = OptionKey.B
        ),
        ObjectiveQuestion(
            id = 8,
            topic = "Cement & Hydration",
            question = "Which apparatus is commonly used to determine the soundness of cement?",
            options = mapOf(
                OptionKey.A to "Vicat apparatus",
                OptionKey.B to "Le Chatelier apparatus",
                OptionKey.C to "Slump cone",
                OptionKey.D to "Flow table"
            ),
            correctAnswer = OptionKey.B
        ),
        ObjectiveQuestion(
            id = 9,
            topic = "Cement & Hydration",
            question = "What is the approximate initial setting time specified for ordinary Portland cement under common standard requirements?",
            options = mapOf(
                OptionKey.A to "10 minutes",
                OptionKey.B to "30 minutes",
                OptionKey.C to "60 minutes",
                OptionKey.D to "120 minutes"
            ),
            correctAnswer = OptionKey.B
        ),
        ObjectiveQuestion(
            id = 10,
            topic = "Cement & Hydration",
            question = "Which type of cement is suitable for mass concrete construction where heat generation needs to be minimized?",
            options = mapOf(
                OptionKey.A to "Rapid-hardening cement",
                OptionKey.B to "Low-heat cement",
                OptionKey.C to "White cement",
                OptionKey.D to "High-alumina cement"
            ),
            correctAnswer = OptionKey.B
        ),
        ObjectiveQuestion(
            id = 11,
            topic = "Aggregates & Water",
            question = "Which of the following is generally classified as fine aggregate?",
            options = mapOf(
                OptionKey.A to "Material passing through a 4.75 mm sieve",
                OptionKey.B to "Material retained on a 20 mm sieve",
                OptionKey.C to "Material retained on a 10 mm sieve",
                OptionKey.D to "Material passing through a 75-micron sieve only"
            ),
            correctAnswer = OptionKey.A
        ),
        ObjectiveQuestion(
            id = 12,
            topic = "Aggregates & Water",
            question = "What is the primary purpose of conducting sieve analysis of aggregates?",
            options = mapOf(
                OptionKey.A to "To determine aggregate strength",
                OptionKey.B to "To determine particle size distribution",
                OptionKey.C to "To determine water absorption",
                OptionKey.D to "To determine aggregate shape"
            ),
            correctAnswer = OptionKey.B
        ),
        ObjectiveQuestion(
            id = 13,
            topic = "Aggregates & Water",
            question = "Which test is used to determine the resistance of coarse aggregates to impact?",
            options = mapOf(
                OptionKey.A to "Crushing value test",
                OptionKey.B to "Abrasion test",
                OptionKey.C to "Aggregate impact value test",
                OptionKey.D to "Flakiness index test"
            ),
            correctAnswer = OptionKey.C
        ),
        ObjectiveQuestion(
            id = 14,
            topic = "Aggregates & Water",
            question = "What does the flakiness index of aggregates represent?",
            options = mapOf(
                OptionKey.A to "Percentage of elongated particles",
                OptionKey.B to "Percentage of flaky particles",
                OptionKey.C to "Percentage of rounded particles",
                OptionKey.D to "Percentage of porous particles"
            ),
            correctAnswer = OptionKey.B
        ),
        ObjectiveQuestion(
            id = 15,
            topic = "Aggregates & Water",
            question = "Which test is commonly used to determine the abrasion resistance of aggregates?",
            options = mapOf(
                OptionKey.A to "Los Angeles abrasion test",
                OptionKey.B to "Slump test",
                OptionKey.C to "Vicat test",
                OptionKey.D to "Soundness test of cement"
            ),
            correctAnswer = OptionKey.A
        ),
        ObjectiveQuestion(
            id = 16,
            topic = "Aggregates & Water",
            question = "What is the approximate specific gravity of normal-weight aggregates?",
            options = mapOf(
                OptionKey.A to "1.0–1.5",
                OptionKey.B to "1.5–2.0",
                OptionKey.C to "2.5–2.8",
                OptionKey.D to "3.5–4.0"
            ),
            correctAnswer = OptionKey.C
        ),
        ObjectiveQuestion(
            id = 17,
            topic = "Aggregates & Water",
            question = "What is the effect of excessive silt content in fine aggregates?",
            options = mapOf(
                OptionKey.A to "Improves the bond between cement and aggregates",
                OptionKey.B to "Increases the water demand and may reduce concrete strength",
                OptionKey.C to "Reduces the cement requirement in all cases",
                OptionKey.D to "Eliminates segregation"
            ),
            correctAnswer = OptionKey.B
        ),
        ObjectiveQuestion(
            id = 18,
            topic = "Aggregates & Water",
            question = "What does the bulking of sand refer to?",
            options = mapOf(
                OptionKey.A to "Reduction in the volume of sand due to drying",
                OptionKey.B to "Increase in the apparent volume of sand due to moisture",
                OptionKey.C to "Increase in the specific gravity of sand",
                OptionKey.D to "Reduction in the particle size of sand"
            ),
            correctAnswer = OptionKey.B
        ),
        ObjectiveQuestion(
            id = 19,
            topic = "Aggregates & Water",
            question = "Which type of water is generally suitable for mixing and curing concrete?",
            options = mapOf(
                OptionKey.A to "Sea water",
                OptionKey.B to "Sewage water",
                OptionKey.C to "Potable water",
                OptionKey.D to "Acidic industrial water"
            ),
            correctAnswer = OptionKey.C
        ),
        ObjectiveQuestion(
            id = 20,
            topic = "Aggregates & Water",
            question = "What is the main effect of using seawater in reinforced concrete?",
            options = mapOf(
                OptionKey.A to "It increases the durability of reinforcement",
                OptionKey.B to "It may cause corrosion of reinforcement due to chloride ions",
                OptionKey.C to "It completely prevents cement hydration",
                OptionKey.D to "It reduces the setting time in every case"
            ),
            correctAnswer = OptionKey.B
        ),
        ObjectiveQuestion(
            id = 21,
            topic = "Fresh Concrete & Workability",
            question = "What is the primary purpose of the slump test?",
            options = mapOf(
                OptionKey.A to "To determine the compressive strength",
                OptionKey.B to "To assess the consistency and workability of fresh concrete",
                OptionKey.C to "To determine the durability",
                OptionKey.D to "To measure the tensile strength"
            ),
            correctAnswer = OptionKey.B
        ),
        ObjectiveQuestion(
            id = 22,
            topic = "Fresh Concrete & Workability",
            question = "What is the standard height of a conventional slump cone?",
            options = mapOf(
                OptionKey.A to "100 mm",
                OptionKey.B to "200 mm",
                OptionKey.C to "300 mm",
                OptionKey.D to "450 mm"
            ),
            correctAnswer = OptionKey.C
        ),
        ObjectiveQuestion(
            id = 23,
            topic = "Fresh Concrete & Workability",
            question = "What is the volume of a standard slump cone approximately?",
            options = mapOf(
                OptionKey.A to "0.005 m³",
                OptionKey.B to "0.01 m³",
                OptionKey.C to "0.02 m³",
                OptionKey.D to "0.05 m³"
            ),
            correctAnswer = OptionKey.B
        ),
        ObjectiveQuestion(
            id = 24,
            topic = "Fresh Concrete & Workability",
            question = "Which type of slump indicates a lack of cohesion in fresh concrete?",
            options = mapOf(
                OptionKey.A to "True slump",
                OptionKey.B to "Shear slump",
                OptionKey.C to "Zero slump",
                OptionKey.D to "Collapse slump"
            ),
            correctAnswer = OptionKey.B
        ),
        ObjectiveQuestion(
            id = 25,
            topic = "Fresh Concrete & Workability",
            question = "Which test is most suitable for determining the workability of very stiff concrete?",
            options = mapOf(
                OptionKey.A to "Slump test",
                OptionKey.B to "Vee-Bee consistometer test",
                OptionKey.C to "Flow table test",
                OptionKey.D to "Penetration test"
            ),
            correctAnswer = OptionKey.B
        ),
        ObjectiveQuestion(
            id = 26,
            topic = "Fresh Concrete & Workability",
            question = "Which test is particularly suitable for determining the workability of concrete with low workability?",
            options = mapOf(
                OptionKey.A to "Compaction factor test",
                OptionKey.B to "Tensile strength test",
                OptionKey.C to "Crushing test",
                OptionKey.D to "Soundness test"
            ),
            correctAnswer = OptionKey.A
        ),
        ObjectiveQuestion(
            id = 27,
            topic = "Fresh Concrete & Workability",
            question = "What does segregation in concrete mean?",
            options = mapOf(
                OptionKey.A to "Separation of the constituents of concrete",
                OptionKey.B to "Upward movement of water",
                OptionKey.C to "Chemical reaction of cement",
                OptionKey.D to "Shrinkage of hardened concrete"
            ),
            correctAnswer = OptionKey.A
        ),
        ObjectiveQuestion(
            id = 28,
            topic = "Fresh Concrete & Workability",
            question = "What is bleeding in fresh concrete?",
            options = mapOf(
                OptionKey.A to "Separation of cement from water",
                OptionKey.B to "Upward movement of water towards the concrete surface",
                OptionKey.C to "Separation of coarse aggregates",
                OptionKey.D to "Formation of cracks in hardened concrete"
            ),
            correctAnswer = OptionKey.B
        ),
        ObjectiveQuestion(
            id = 29,
            topic = "Fresh Concrete & Workability",
            question = "What is the main purpose of compaction of fresh concrete?",
            options = mapOf(
                OptionKey.A to "To increase the water-cement ratio",
                OptionKey.B to "To remove entrapped air and achieve a dense concrete mass",
                OptionKey.C to "To increase segregation",
                OptionKey.D to "To reduce the cement content"
            ),
            correctAnswer = OptionKey.B
        ),
        ObjectiveQuestion(
            id = 30,
            topic = "Fresh Concrete & Workability",
            question = "Which equipment is commonly used for compacting concrete?",
            options = mapOf(
                OptionKey.A to "Vibrator",
                OptionKey.B to "Theodolite",
                OptionKey.C to "Level instrument",
                OptionKey.D to "Compression testing machine"
            ),
            correctAnswer = OptionKey.A
        ),
        ObjectiveQuestion(
            id = 31,
            topic = "Hardened Concrete & Strength",
            question = "What is the characteristic compressive strength of M25 grade concrete at 28 days?",
            options = mapOf(
                OptionKey.A to "20 MPa",
                OptionKey.B to "25 MPa",
                OptionKey.C to "30 MPa",
                OptionKey.D to "35 MPa"
            ),
            correctAnswer = OptionKey.B
        ),
        ObjectiveQuestion(
            id = 32,
            topic = "Hardened Concrete & Strength",
            question = "What is the standard age commonly adopted for determining the characteristic compressive strength of concrete?",
            options = mapOf(
                OptionKey.A to "3 days",
                OptionKey.B to "7 days",
                OptionKey.C to "14 days",
                OptionKey.D to "28 days"
            ),
            correctAnswer = OptionKey.D
        ),
        ObjectiveQuestion(
            id = 33,
            topic = "Hardened Concrete & Strength",
            question = "Which test is commonly used to determine the compressive strength of hardened concrete?",
            options = mapOf(
                OptionKey.A to "Slump test",
                OptionKey.B to "Cube compression test",
                OptionKey.C to "Vicat test",
                OptionKey.D to "Flow table test"
            ),
            correctAnswer = OptionKey.B
        ),
        ObjectiveQuestion(
            id = 34,
            topic = "Hardened Concrete & Strength",
            question = "What is the standard size of a concrete cube commonly used for compressive strength testing?",
            options = mapOf(
                OptionKey.A to "100 mm × 100 mm × 100 mm",
                OptionKey.B to "150 mm × 150 mm × 150 mm",
                OptionKey.C to "200 mm × 200 mm × 200 mm",
                OptionKey.D to "300 mm × 300 mm × 300 mm"
            ),
            correctAnswer = OptionKey.B
        ),
        ObjectiveQuestion(
            id = 35,
            topic = "Hardened Concrete & Strength",
            question = "Which test is commonly used to determine the tensile strength of concrete indirectly?",
            options = mapOf(
                OptionKey.A to "Slump test",
                OptionKey.B to "Split-cylinder test",
                OptionKey.C to "Compaction factor test",
                OptionKey.D to "Vee-Bee test"
            ),
            correctAnswer = OptionKey.B
        ),
        ObjectiveQuestion(
            id = 36,
            topic = "Hardened Concrete & Strength",
            question = "Which test is used to assess the flexural strength of concrete?",
            options = mapOf(
                OptionKey.A to "Beam test",
                OptionKey.B to "Slump test",
                OptionKey.C to "Vicat test",
                OptionKey.D to "Sieve analysis"
            ),
            correctAnswer = OptionKey.A
        ),
        ObjectiveQuestion(
            id = 37,
            topic = "Concrete Fundamentals & Durability",
            question = "Which of the following is the primary function of cement in concrete?",
            options = mapOf(
                OptionKey.A to "To increase the volume of concrete",
                OptionKey.B to "To bind the aggregates together",
                OptionKey.C to "To reduce the weight of concrete",
                OptionKey.D to "To prevent segregation"
            ),
            correctAnswer = OptionKey.B
        ),
        ObjectiveQuestion(
            id = 38,
            topic = "Concrete Fundamentals & Durability",
            question = "What is the approximate specific gravity of ordinary Portland cement?",
            options = mapOf(
                OptionKey.A to "2.15",
                OptionKey.B to "2.65",
                OptionKey.C to "3.15",
                OptionKey.D to "3.50"
            ),
            correctAnswer = OptionKey.C
        ),
        ObjectiveQuestion(
            id = 39,
            topic = "Concrete Fundamentals & Durability",
            question = "Which of the following tests is commonly used to determine the workability of fresh concrete?",
            options = mapOf(
                OptionKey.A to "Compression test",
                OptionKey.B to "Slump test",
                OptionKey.C to "Impact test",
                OptionKey.D to "Tensile test"
            ),
            correctAnswer = OptionKey.B
        ),
        ObjectiveQuestion(
            id = 40,
            topic = "Concrete Fundamentals & Durability",
            question = "What is the main purpose of curing concrete?",
            options = mapOf(
                OptionKey.A to "To increase the rate of evaporation",
                OptionKey.B to "To maintain adequate moisture and temperature for hydration",
                OptionKey.C to "To reduce the cement content",
                OptionKey.D to "To increase the water-cement ratio"
            ),
            correctAnswer = OptionKey.B
        ),
        ObjectiveQuestion(
            id = 41,
            topic = "Concrete Fundamentals & Durability",
            question = "Which chemical compound is mainly responsible for the early strength development of Portland cement?",
            options = mapOf(
                OptionKey.A to "Tricalcium silicate (C₃S)",
                OptionKey.B to "Dicalcium silicate (C₂S)",
                OptionKey.C to "Tricalcium aluminate (C₃A)",
                OptionKey.D to "Tetracalcium aluminoferrite (C₄AF)"
            ),
            correctAnswer = OptionKey.A
        ),
        ObjectiveQuestion(
            id = 42,
            topic = "Concrete Fundamentals & Durability",
            question = "What is the standard size of a concrete cube used for compressive strength testing in many laboratories?",
            options = mapOf(
                OptionKey.A to "100 mm × 100 mm × 100 mm",
                OptionKey.B to "150 mm × 150 mm × 150 mm",
                OptionKey.C to "200 mm × 200 mm × 200 mm",
                OptionKey.D to "300 mm × 300 mm × 300 mm"
            ),
            correctAnswer = OptionKey.B
        ),
        ObjectiveQuestion(
            id = 43,
            topic = "Concrete Fundamentals & Durability",
            question = "Which of the following factors significantly affects the strength of concrete?",
            options = mapOf(
                OptionKey.A to "Water-cement ratio",
                OptionKey.B to "Colour of aggregates",
                OptionKey.C to "Shape of the mixing container",
                OptionKey.D to "Colour of cement"
            ),
            correctAnswer = OptionKey.A
        ),
        ObjectiveQuestion(
            id = 44,
            topic = "Concrete Fundamentals & Durability",
            question = "What is the primary purpose of using admixtures in concrete?",
            options = mapOf(
                OptionKey.A to "To replace all cement in concrete",
                OptionKey.B to "To modify the properties of fresh or hardened concrete",
                OptionKey.C to "To eliminate the need for aggregates",
                OptionKey.D to "To increase the water content only"
            ),
            correctAnswer = OptionKey.B
        ),
        ObjectiveQuestion(
            id = 45,
            topic = "Concrete Fundamentals & Durability",
            question = "Which type of cement is most suitable for construction in areas exposed to sulphate-rich soil or groundwater?",
            options = mapOf(
                OptionKey.A to "Rapid-hardening cement",
                OptionKey.B to "Sulphate-resisting cement",
                OptionKey.C to "Low-heat cement",
                OptionKey.D to "White cement"
            ),
            correctAnswer = OptionKey.B
        ),
        ObjectiveQuestion(
            id = 46,
            topic = "Concrete Fundamentals & Durability",
            question = "What is the main cause of segregation in fresh concrete?",
            options = mapOf(
                OptionKey.A to "Proper compaction",
                OptionKey.B to "Excessive water or improper handling",
                OptionKey.C to "Adequate curing",
                OptionKey.D to "Use of well-graded aggregates"
            ),
            correctAnswer = OptionKey.B
        ),
        ObjectiveQuestion(
            id = 47,
            topic = "Concrete Fundamentals & Durability",
            question = "What does bleeding in concrete refer to?",
            options = mapOf(
                OptionKey.A to "Separation of coarse aggregates from cement paste",
                OptionKey.B to "Upward movement of water to the surface of freshly placed concrete",
                OptionKey.C to "Loss of cement during mixing",
                OptionKey.D to "Formation of cracks due to shrinkage"
            ),
            correctAnswer = OptionKey.B
        ),
        ObjectiveQuestion(
            id = 48,
            topic = "Concrete Fundamentals & Durability",
            question = "Which of the following methods is commonly used to determine the workability of very stiff concrete?",
            options = mapOf(
                OptionKey.A to "Slump test",
                OptionKey.B to "Compaction factor test",
                OptionKey.C to "Vee-Bee consistometer test",
                OptionKey.D to "Flow table test"
            ),
            correctAnswer = OptionKey.C
        ),
        ObjectiveQuestion(
            id = 49,
            topic = "Concrete Fundamentals & Durability",
            question = "What is the approximate characteristic compressive strength of M25 grade concrete at 28 days?",
            options = mapOf(
                OptionKey.A to "20 MPa",
                OptionKey.B to "25 MPa",
                OptionKey.C to "30 MPa",
                OptionKey.D to "35 MPa"
            ),
            correctAnswer = OptionKey.B
        ),
        ObjectiveQuestion(
            id = 50,
            topic = "Concrete Fundamentals & Durability",
            question = "Which of the following is the most common cause of plastic shrinkage cracks in concrete?",
            options = mapOf(
                OptionKey.A to "Excessive evaporation of surface water",
                OptionKey.B to "Excessive aggregate size",
                OptionKey.C to "Low cement content only",
                OptionKey.D to "Excessive curing"
            ),
            correctAnswer = OptionKey.A
        )
    )

    fun getShuffledMockTest(count: Int = 10): List<ObjectiveQuestion> {
        return allQuestions.shuffled().take(count)
    }
}
