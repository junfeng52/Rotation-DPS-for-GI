package com.github.junfeng52.rotationdpsforgi.model

import com.github.junfeng52.rotationdpsforgi.enumerator.ArtifactType

data class Artifacts(
    val artifactsMap: MutableMap<ArtifactType, Artifact> = mutableMapOf()
) {
    val stats: Stats
        get() {
            return artifactsMap.values.fold(Stats()) { current, other -> current + other.stats }
        }

    fun add(artifact: Artifact) {
        artifactsMap[artifact.type] = artifact
    }
}