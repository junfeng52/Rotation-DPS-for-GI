package com.github.junfeng52.rotationdpsforgi.model

import com.github.junfeng52.rotationdpsforgi.enumerator.ArtifactType

data class Artifact(
    val type: ArtifactType,
    var mainStats: Stats = Stats(),
    var subStats: Stats = Stats(),
    val set: String = "",
    /** Nivel del artefacto (0–20). Determina el valor de la estadística principal. */
    val level: Int = 20
) {
    val stats: Stats
        get() = mainStats + subStats

    /** Imagen de la pieza según su conjunto (null si no hay conjunto o no existe esa pieza). */
    val imageId: Int?
        get() = ArtifactSetImages.of(set, type)
}
