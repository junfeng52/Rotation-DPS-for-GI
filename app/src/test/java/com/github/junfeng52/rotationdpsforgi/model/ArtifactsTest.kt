package com.github.junfeng52.rotationdpsforgi.model

import com.github.junfeng52.rotationdpsforgi.attribute.ArtifactType
import org.junit.Test
import org.junit.jupiter.api.Assertions.*


class ArtifactsTest {
    @Test
    fun getAllArtifactsStats() {
        val artifacts: Artifacts = Artifacts()


        val artifact1: Artifact = Artifact(ArtifactType.Flower)

        val artifact2: Artifact = Artifact(ArtifactType.Feather)

        val artifact3: Artifact = Artifact(ArtifactType.Timepiece)

        val artifact4: Artifact = Artifact(ArtifactType.Goblet)

        val artifact5: Artifact = Artifact(ArtifactType.Headgear)


        artifacts.add(artifact1)
        artifacts.add(artifact2)
        artifacts.add(artifact3)
        artifacts.add(artifact4)
        artifacts.add(artifact5)

    }
}