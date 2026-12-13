package com.daniel.recyclingquiz.domain

enum class QuizTopic(
    val topicTitle: String,
    val tip: String,
    val questions: String,
    val questionNumber: Int,
    val options: List<String>,
    val correctAnswer: Int,
    val explanation: String
)
{
    //Topic 1: Plastic & Metal
    PLASTIC_1(
        topicTitle = "Topic 1 of 4: Plastic & Metal",
        tip = "Rinse plastic bottles, tubs, and trays before putting them in the Burgundy Bin.",
        questions = "Where should a rinsed plastic milk bottle go?",
        questionNumber = 1,
        options = listOf("A. Blue bin", "B. Burgundy bin", "C. Grey general bin"),
        correctAnswer = 1,
        explanation = "Plastic bottles go in the Burgundy bin - give them a quick rinse first (Dundee Council)."
    ),
    PLASTIC_2(
        topicTitle = "Topic 1 of 4: Plastic & Metal",
        tip = "Metal food tins, drinks cans, and clean foil are all accepted in the Burgundy Bin.",
        questions = "Where should an empty aluminium drinks can go?",
        questionNumber = 2,
        options = listOf("A. Burgundy bin", "B. Blue bin", "C. Grey general bin"),
        correctAnswer = 0,
        explanation = "Empty drinks cans and food tins are recycled in the Burgundy bin (Dundee Council)."
    ),
    PLASTIC_3(
        topicTitle = "Topic 1 of 4: Plastic & Metal",
        tip = "Soft plastics like crisp packets and cling film cannot be recycled in household bins.",
        questions = "Where should an empty crisp packet go at home?",
        questionNumber = 3,
        options = listOf("A. Blue bin", "B. Burgundy bin", "C. Grey general bin"),
        correctAnswer = 2,
        explanation = "Crisp packets and soft films are not accepted in kerbside recycling. Use the Grey bin or a supermarket soft-plastic drop-off."
    ),
    PLASTIC_4(
        topicTitle = "Topic 1 of 4: Plastic & Metal",
        tip = "Empty aerosol cans (like deodorant) can be recycled: just do not pierce or squash them.",
        questions = "Where should an empty metal aerosol can go?",
        questionNumber = 4,
        options = listOf("A. Grey general bin", "B. Burgundy bin", "C. Blue bin"),
        correctAnswer = 1,
        explanation = "Empty aerosols go in the Burgundy bin with plastic and metal packaging (Dundee Council)."
    ),

    //Topic 2: Paper & Card
    PAPER_1(
        topicTitle = "Topic 2 of 4: Paper & Card",
        tip = "Keep paper & cardboard clean, dry and flattened for the Blue Bin.",
        questions = "Where should a clean, flattened cardboard delivery box go?",
        questionNumber = 1,
        options = listOf("A. Blue bin", "B. Burgundy bin", "C. Grey general bin"),
        correctAnswer = 0,
        explanation = "Blue bin takes clean, flattened cardboard (Dundee Council)."
    ),
    PAPER_2(
        topicTitle = "Topic 2 of 4: Paper & Card",
        tip = "Greasy or food-stained cardboard cannot be recycled: only clean, dry paper goes in the Blue Bin.",
        questions = "Where should a greasy, cheese-stained pizza box go?",
        questionNumber = 2,
        options = listOf("A. Blue bin", "B. Burgundy bin", "C. Grey general bin"),
        correctAnswer = 2,
        explanation = "Grease contaminates paper recycling, so soiled pizza boxes belong in the Grey general bin (Dundee Council)."
    ),
    PAPER_3(
        topicTitle = "Topic 2 of 4: Paper & Card",
        tip = "Newspapers, magazines, junk mail, and envelopes all belong in the Blue Bin.",
        questions = "Where should old newspapers and magazines go?",
        questionNumber = 3,
        options = listOf("A. Blue bin", "B. Burgundy bin", "C. Food waste caddy"),
        correctAnswer = 0,
        explanation = "Clean paper such as newspapers and magazines is recycled in the Blue bin (Dundee Council)."
    ),
    PAPER_4(
        topicTitle = "Topic 2 of 4: Paper & Card",
        tip = "Food & drink cartons (Tetra Paks) have plastic/foil layers, so they go in the Burgundy Bin, not Blue.",
        questions = "Where should a rinsed cardboard juice carton (Tetra Pak) go?",
        questionNumber = 4,
        options = listOf("A. Blue bin", "B. Burgundy bin", "C. Grey general bin"),
        correctAnswer = 1,
        explanation = "In Dundee, rinsed food and drink cartons go in the Burgundy bin, not the Blue paper bin (Dundee Council)."
    ),

    //Topic 3: Glass
    GLASS_1(
        topicTitle = "Topic 3 of 4: Glass",
        tip = "Glass bottles and jars are NOT collected in the Burgundy or Blue bins: use local Glass Recycling Points.",
        questions = "Where should an empty, rinsed glass jam jar go?",
        questionNumber = 1,
        options = listOf("A. Glass recycling point", "B. Burgundy bin", "C. Blue bin"),
        correctAnswer = 0,
        explanation = "Glass bottles and jars should be taken to a local Dundee glass recycling point / bottle bank."
    ),
    GLASS_2(
        topicTitle = "Topic 3 of 4: Glass",
        tip = "Always empty and rinse glass bottles before dropping them off at a bottle bank.",
        questions = "What should you do before recycling a glass sauce bottle?",
        questionNumber = 2,
        options = listOf("A. Smash it first", "B. Empty and rinse it", "C. Put it in a plastic bag"),
        correctAnswer = 1,
        explanation = "Empty and rinse glass bottles and place them loose into the glass bank: never in plastic bags."
    ),
    GLASS_3(
        topicTitle = "Topic 3 of 4: Glass",
        tip = "Drinking glasses, Pyrex, and mirrors melt at a different temperature and cannot go in bottle banks.",
        questions = "Where should a broken drinking glass or Pyrex dish go?",
        questionNumber = 3,
        options = listOf("A. Glass recycling point", "B. Burgundy bin", "C. Grey general bin (wrapped)"),
        correctAnswer = 2,
        explanation = "Drinking glasses and Pyrex cannot be recycled with bottle glass. Wrap them safely for the Grey general bin."
    ),
    GLASS_4(
        topicTitle = "Topic 3 of 4: Glass",
        tip = "Metal lids from glass jars can be recycled separately in the Burgundy Bin.",
        questions = "Where does the clean metal lid from a glass jar go?",
        questionNumber = 4,
        options = listOf("A. Burgundy bin", "B. Blue bin", "C. Food waste caddy"),
        correctAnswer = 0,
        explanation = "Clean metal jar lids can be recycled in the Burgundy bin (Dundee Council)."
    ),

    //Topic 4: Food Waste
    FOOD_1(
        topicTitle = "Topic 4 of 4: Food Waste",
        tip = "Fruit & veg peelings, leftovers, and plate scrapings belong in your Food Waste Caddy.",
        questions = "Where should banana peels and vegetable scraps go?",
        questionNumber = 1,
        options = listOf("A. Food waste caddy", "B. Blue bin", "C. Burgundy bin"),
        correctAnswer = 0,
        explanation = "All fruit and vegetable peelings go in the Food waste caddy to be turned into compost and energy."
    ),
    FOOD_2(
        topicTitle = "Topic 4 of 4: Food Waste",
        tip = "Tea bags, coffee grounds, and eggshells are all welcome in the Food Waste Caddy.",
        questions = "Where should used tea bags and coffee grounds go?",
        questionNumber = 2,
        options = listOf("A. Grey general bin", "B. Food waste caddy", "C. Blue bin"),
        correctAnswer = 1,
        explanation = "Tea bags and coffee grounds can go straight into your Food waste caddy (Dundee Council)."
    ),
    FOOD_3(
        topicTitle = "Topic 4 of 4: Food Waste",
        tip = "Never use standard plastic carrier bags to line your food caddy: use compostable liners or newspaper.",
        questions = "What should you use to line your food waste caddy?",
        questionNumber = 3,
        options = listOf("A. Any plastic bag", "B. Aluminium foil", "C. Compostable liner or newspaper"),
        correctAnswer = 2,
        explanation = "Regular plastic bags contaminate food waste. Use compostable liners, newspaper, or no liner at all."
    ),
    FOOD_4(
        topicTitle = "Topic 4 of 4: Food Waste",
        tip = "Both cooked and raw food waste including meat, fish, and bones can go in the Food Waste Caddy.",
        questions = "Where should cooked food leftovers and chicken bones go?",
        questionNumber = 4,
        options = listOf("A. Food waste caddy", "B. Burgundy bin", "C. Grey general bin"),
        correctAnswer = 0,
        explanation = "Cooked leftovers, meat, and bones are all accepted in the Food waste caddy (Dundee Council)."
    );

    fun toQuizQuestion(): QuizQuestion {
        return QuizQuestion(
            id = ordinal + 1,
            topicTitle = topicTitle,
            questionNumber = questionNumber,
            tip = tip,
            questionText = questions,
            options = options,
            correctAnswerIndex = correctAnswer,
            explanation = explanation
        )
    }

    companion object {
        fun toQuestionList(): List<QuizQuestion> {
            return entries.map { it.toQuizQuestion() }
        }
    }
}