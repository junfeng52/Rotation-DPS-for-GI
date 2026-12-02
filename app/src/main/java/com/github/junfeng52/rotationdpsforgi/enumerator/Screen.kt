package com.github.junfeng52.rotationdpsforgi.enumerator

import kotlinx.serialization.Serializable

@Serializable
sealed class Screen {
    @Serializable
    data object General : Screen()

    @Serializable
    data object Stats : Screen()

    @Serializable
    data object Character : Screen()

    @Serializable
    data object Team : Screen()

    @Serializable
    data object Artifacts : Screen()
}
