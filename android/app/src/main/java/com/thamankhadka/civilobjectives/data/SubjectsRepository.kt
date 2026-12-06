package com.thamankhadka.civilobjectives.data

import com.thamankhadka.civilobjectives.model.CivilSubject

object SubjectsRepository {
    val subjects: List<CivilSubject> = listOf(
        CivilSubject(
            id = "concrete-technology",
            title = "Concrete Technology",
            shortTitle = "Concrete",
            description = "Cement hydration, aggregates, mixing water, fresh concrete workability, cube strength, and durability.",
            totalQuestions = 50,
            examQuestionsCount = 10,
            isAvailable = true,
            topics = listOf(
                "Cement & Hydration",
                "Aggregates & Water",
                "Fresh Concrete & Workability",
                "Hardened Concrete & Strength"
            )
        ),
        CivilSubject(
            id = "structural-engineering",
            title = "Structural Engineering",
            shortTitle = "Structural",
            description = "Bending moments, RCC design principles, steel trusses, indeterminate frames, and seismic resistance.",
            totalQuestions = 0,
            examQuestionsCount = 10,
            isAvailable = false,
            topics = listOf("Structural Analysis", "RCC Design", "Steel Structures")
        ),
        CivilSubject(
            id = "geotechnical-engineering",
            title = "Geotechnical Engineering",
            shortTitle = "Geotech",
            description = "Soil classification, shear strength, consolidation, bearing capacity, and shallow or deep foundations.",
            totalQuestions = 0,
            examQuestionsCount = 10,
            isAvailable = false,
            topics = listOf("Soil Mechanics", "Foundation Design", "Slope Stability")
        ),
        CivilSubject(
            id = "transportation-engineering",
            title = "Transportation Engineering",
            shortTitle = "Transport",
            description = "Geometric highway design, flexible and rigid pavements, traffic capacity, and bituminous mix testing.",
            totalQuestions = 0,
            examQuestionsCount = 10,
            isAvailable = false,
            topics = listOf("Highway Geometry", "Pavement Materials", "Traffic Flow")
        ),
        CivilSubject(
            id = "hydraulics-water-resources",
            title = "Hydraulics & Water Resources",
            shortTitle = "Hydraulics",
            description = "Open-channel flow, pipe networks, hydrology, dams, spillways, and irrigation canal design.",
            totalQuestions = 0,
            examQuestionsCount = 10,
            isAvailable = false,
            topics = listOf("Fluid Mechanics", "Open Channel Flow", "Hydrology")
        ),
        CivilSubject(
            id = "surveying-geomatics",
            title = "Surveying & Geomatics",
            shortTitle = "Surveying",
            description = "Leveling, traversing, theodolite observations, curve setting, and modern total station mapping.",
            totalQuestions = 0,
            examQuestionsCount = 10,
            isAvailable = false,
            topics = listOf("Leveling & Contours", "Theodolite Traversing", "Curves")
        )
    )
}
