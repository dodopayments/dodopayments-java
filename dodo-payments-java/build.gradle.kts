import org.jetbrains.dokka.gradle.DokkaExtension

plugins {
    id("dodo-payments.kotlin")
    id("dodo-payments.publish")
}

dependencies {
    api(project(":dodo-payments-java-client-okhttp"))
}

// This project has no sources. Its docs cover the sources of all the published projects.
configure<DokkaExtension> {
    dokkaSourceSets.named("main") {
        listOf("dodo-payments-java-core", "dodo-payments-java-client-okhttp").forEach {
            sourceRoots.from(rootProject.file("$it/src/main/kotlin"))
        }
    }
}
