package com.github.junfeng52.rotationdpsforgi.model

import com.github.junfeng52.rotationdpsforgi.attribute.ArtifactType

data class Artifact(val type: ArtifactType,val stats: Stats = Stats()) {
}