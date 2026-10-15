package com.github.junfeng52.rotationdpsforgi.model

import com.github.junfeng52.rotationdpsforgi.attribute.ArtifactType

data class Artifacts (
    val artifactsMap: MutableMap<ArtifactType,Artifact> = mutableMapOf<ArtifactType, Artifact>()
){
    val stats: Stats
        get() {
            return artifactsMap.values.fold(Stats()) { current, other -> current + other.stats }
        }
}