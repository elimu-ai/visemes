package ai.elimu.visemes.viseme

import ai.elimu.model.v2.enums.content.sound.Viseme

/**
 * The mouth shape that is drawn for a [Viseme]: a simplified, cartoon-style version of the real
 * mouth position.
 *
 * The viseme(s) of each sound come with the sound itself, from the elimu.ai Content Provider.
 */
val Viseme.lipShape: LipShape
    get() = when (this) {
        // Consonants

        // /p/ /b/ /m/ — lips pressed together.
        Viseme.BILABIAL -> pose(0.00f, 0.50f, 0.00f, 0.0f, 0.00f, 0f, 0.30f, 0f)

        // /f/ /v/ — upper teeth resting on the lower lip.
        Viseme.LABIODENTAL -> pose(0.22f, 0.65f, 0.00f, 1.0f, 0.00f, 1f, 0.30f, 0f)

        // /θ/ /ð/ — tongue tip pushed out between the teeth.
        Viseme.DENTAL -> pose(0.22f, 0.60f, 0.00f, 1.0f, 0.80f, 0f, 0.70f, 1f)

        // /t/ /d/ /n/ /l/ — tongue tip raised behind the upper teeth.
        Viseme.ALVEOLAR -> pose(0.20f, 0.60f, 0.00f, 0.9f, 0.70f, 0f, 0.95f, 0f)

        // /s/ /z/ — teeth almost closed, lips spread.
        Viseme.SIBILANT -> pose(0.10f, 0.80f, 0.00f, 1.0f, 1.00f, 0f, 0.80f, 0f)

        // /ʃ/ /ʒ/ /tʃ/ /dʒ/ — lips rounded and pushed forward, teeth close together.
        Viseme.POSTALVEOLAR -> pose(0.22f, 0.38f, 0.90f, 1.0f, 0.60f, 0f, 0.75f, 0f)

        // /j/ — lips spread, middle of the tongue raised.
        Viseme.PALATAL -> pose(0.15f, 0.80f, 0.00f, 0.8f, 0.40f, 0f, 0.90f, 0f)

        // /k/ /g/ /ŋ/ — mouth a little open, back of the tongue raised.
        Viseme.VELAR -> pose(0.35f, 0.58f, 0.05f, 0.5f, 0.25f, 0f, 0.65f, 0f)

        // /h/ — relaxed, slightly open mouth.
        Viseme.GLOTTAL -> pose(0.40f, 0.58f, 0.05f, 0.4f, 0.10f, 0f, 0.30f, 0f)

        // /r/ — lips slightly rounded, tongue pulled up and back.
        Viseme.RHOTIC -> pose(0.30f, 0.40f, 0.55f, 0.5f, 0.20f, 0f, 0.80f, 0f)

        // /w/ — small, rounded lips.
        Viseme.LABIAL_VELAR -> pose(0.18f, 0.20f, 1.00f, 0.0f, 0.00f, 0f, 0.60f, 0f)

        // Vowels

        // /ɑ/ /a/ /ɒ/ — jaw dropped, mouth wide open.
        Viseme.OPEN_BACK -> pose(0.95f, 0.60f, 0.10f, 0.5f, 0.15f, 0f, 0.00f, 0f)

        // /æ/ — mouth open and spread.
        Viseme.NEAR_OPEN_FRONT -> pose(0.75f, 0.90f, 0.00f, 0.7f, 0.30f, 0f, 0.20f, 0f)

        // /ɛ/ /e/ — mouth half open and spread.
        Viseme.MID_FRONT -> pose(0.50f, 0.78f, 0.00f, 0.6f, 0.30f, 0f, 0.40f, 0f)

        // /i/ /ɪ/ — lips spread into a smile, teeth showing, tongue high.
        Viseme.CLOSE_FRONT -> pose(0.18f, 0.95f, 0.00f, 0.9f, 0.70f, 0f, 0.80f, 0f)

        // /ə/ /ʌ/ /ɜ/ — relaxed, half-open mouth.
        Viseme.MID_CENTRAL -> pose(0.40f, 0.55f, 0.10f, 0.4f, 0.15f, 0f, 0.30f, 0f)

        // /ɔ/ /o/ — jaw half open, lips rounded.
        Viseme.MID_BACK_ROUNDED -> pose(0.60f, 0.35f, 0.85f, 0.3f, 0.00f, 0f, 0.10f, 0f)

        // /u/ /ʊ/ — small, tightly rounded lips.
        Viseme.CLOSE_BACK_ROUNDED -> pose(0.20f, 0.20f, 1.00f, 0.0f, 0.00f, 0f, 0.50f, 0f)
    }

/**
 * Compact way of writing a [LipShape], in the same order as its properties:
 * jaw open, lip spread, lip round, upper teeth, lower teeth, lip tuck, tongue raise, tongue out.
 */
private fun pose(
    jawOpen: Float,
    lipSpread: Float,
    lipRound: Float,
    upperTeeth: Float,
    lowerTeeth: Float,
    lipTuck: Float,
    tongueRaise: Float,
    tongueOut: Float
) = LipShape(
    jawOpen = jawOpen,
    lipSpread = lipSpread,
    lipRound = lipRound,
    upperTeeth = upperTeeth,
    lowerTeeth = lowerTeeth,
    lipTuck = lipTuck,
    tongueRaise = tongueRaise,
    tongueOut = tongueOut
)
