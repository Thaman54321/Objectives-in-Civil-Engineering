package com.thamankhadka.civilobjectives.data

import com.thamankhadka.civilobjectives.model.CivilQuote

object QuotesRepository {
    val quotes: List<CivilQuote> = listOf(
        CivilQuote(
            id = 1,
            text = "Scientists investigate that which already is; engineers create that which has never been.",
            author = "Theodore von Kármán",
            role = "Aerospace & Structural Mechanics Pioneer"
        ),
        CivilQuote(
            id = 2,
            text = "Structural engineering is the art of molding materials we do not wholly understand into shapes we cannot precisely analyze, so as to withstand forces we cannot really assess.",
            author = "Dr. E.H. Brown",
            role = "Structural Engineering Educator"
        ),
        CivilQuote(
            id = 3,
            text = "Architecture begins where engineering ends, and great infrastructure stands where both meet in harmony.",
            author = "Walter Gropius",
            role = "Architect & Design Educator"
        ),
        CivilQuote(
            id = 4,
            text = "Quality is never an accident; it is always the result of intelligent effort, sound materials, and disciplined execution.",
            author = "John Ruskin",
            role = "Architectural Thinker"
        ),
        CivilQuote(
            id = 5,
            text = "A good engineer thinks in reverse: before pouring a single cubic meter of concrete, you see how the structure stands fifty years later.",
            author = "Fazlur Rahman Khan",
            role = "Father of Tubular Structural Design"
        ),
        CivilQuote(
            id = 6,
            text = "The soil never forgets a shortcut in investigation; respect the ground before you load it.",
            author = "Karl Terzaghi",
            role = "Father of Soil Mechanics"
        ),
        CivilQuote(
            id = 7,
            text = "Every bridge built across a river connects not only two banks of earth, but generations of human progress.",
            author = "John A. Roebling",
            role = "Civil & Suspension Bridge Engineer"
        ),
        CivilQuote(
            id = 8,
            text = "Precision in fundamentals is the quiet foundation upon which every monumental span is supported.",
            author = "Othmar Ammann",
            role = "Master Bridge Engineer"
        ),
        CivilQuote(
            id = 9,
            text = "Concrete is liquid stone—when proportioned with care and cured with patience, it outlasts empires.",
            author = "Eugène Freyssinet",
            role = "Pioneer of Prestressed Concrete"
        ),
        CivilQuote(
            id = 10,
            text = "Civil engineering is the noblest practice of turning physical laws into safe shelter, clean water, and open roads.",
            author = "Thomas Telford",
            role = "First President, Institution of Civil Engineers"
        ),
        CivilQuote(
            id = 11,
            text = "Do not guess what can be tested; let the sieve, the slump cone, and the compression machine speak the truth.",
            author = "Duff Abrams",
            role = "Concrete Materials Researcher"
        ),
        CivilQuote(
            id = 12,
            text = "Strength without durability is temporary; design every mix and member for the environment it must endure.",
            author = "P. Kumar Mehta",
            role = "Concrete Technology Scholar"
        ),
        CivilQuote(
            id = 13,
            text = "Daily practice of core concepts transforms complex codes and standards into second-nature engineering judgment.",
            author = "Thaman Bahadur Khadka",
            role = "App Creator & Civil Engineering Educator"
        ),
        CivilQuote(
            id = 14,
            text = "Roads, dams, and foundations rarely ask for applause, yet civilization moves safely because civil engineers cared about every detail.",
            author = "Isambard Kingdom Brunel",
            role = "Civil & Railway Engineering Pioneer"
        ),
        CivilQuote(
            id = 15,
            text = "Master the fundamentals one objective at a time—great structures are built one verified calculation after another.",
            author = "Hardy Cross",
            role = "Structural Analysis Innovator"
        )
    )
}
