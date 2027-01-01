plugins {
    id("dodo-payments.kotlin")
    id("dodo-payments.publish")
}

dependencies {
    api(project(":dodo-payments-java-core"))

    implementation("com.squareup.okhttp3:okhttp:5.5.1")

    testImplementation(kotlin("test"))
    testImplementation("org.assertj:assertj-core:3.27.7")
    testImplementation("org.wiremock:wiremock-standalone:3.13.3")
}
