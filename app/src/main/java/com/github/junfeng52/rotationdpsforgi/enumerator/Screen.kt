package com.github.junfeng52.rotationdpsforgi.enumerator

import com.github.junfeng52.rotationdpsforgi.model.Character
import kotlinx.serialization.Serializable

@Serializable
sealed class Screen {
    @Serializable
    data object GeneralScreen : Screen()

    @Serializable
    data object StatsScreen : Screen()

    @Serializable
    data object CharactersScreen : Screen()

    @Serializable
    data class CharacterScreen(
        val characterName: String
    ) : Screen()

    @Serializable
    data object TeamScreen : Screen()

    @Serializable
    data object ArtifactsScreen : Screen()

    @Serializable
    data object RotationScreen : Screen()

    @Serializable
    data object InventoryScreen : Screen()

    @Serializable
    data object OptimizerScreen : Screen()
}
