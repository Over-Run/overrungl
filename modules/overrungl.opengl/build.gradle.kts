plugins {
    id("module.conventions")
    id("submodule.conventions")
}

overrunglModule {
    artifactName = "overrungl-opengl"
    publishInfo = Artifact.OPENGL
    lwjglArtifactName = "lwjgl-opengl"
}
