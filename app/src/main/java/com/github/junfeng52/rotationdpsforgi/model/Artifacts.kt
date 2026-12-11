package com.github.junfeng52.rotationdpsforgi.model

import androidx.compose.runtime.mutableStateMapOf
import com.github.junfeng52.rotationdpsforgi.enumerator.ArtifactType

data class Artifacts(
    val artifactsMap: MutableMap<ArtifactType, Artifact> = mutableStateMapOf()
) {
    val stats: Stats
        get() = artifactsMap.values.fold(Stats(HashMap())) { current, other -> current + other.stats }

    fun add(artifact: Artifact) {
        artifactsMap[artifact.type] = artifact
    }

    fun remove(type: ArtifactType) {
        artifactsMap.remove(type)
    }
}
