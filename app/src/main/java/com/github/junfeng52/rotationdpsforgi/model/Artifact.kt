package com.github.junfeng52.rotationdpsforgi.model

import com.github.junfeng52.rotationdpsforgi.enumerator.ArtifactType

data class Artifact(
    val type: ArtifactType,
    var mainStats: Stats = Stats(),
    var subStats: Stats = Stats(),
    val set: String = ""
) {
    val stats: Stats
        get() = mainStats + subStats
}
