plugins {
    id("dodo-payments.java")
    application
}

repositories {
    mavenCentral()
}

dependencies {
    implementation(project(":dodo-payments-java-core"))
    implementation(project(":dodo-payments-java-client-okhttp"))
}

tasks.withType<JavaCompile>().configureEach {
    // Allow using more modern APIs, like `List.of` and `Map.of`, in examples.
    options.release.set(9)
}

// Each Java sample of the README must compile on Java 8. An error has the line number of the README.
val readmeSamples = tasks.register("readmeSamples") {
    val readme = rootProject.file("README.md")
    val directory = layout.buildDirectory.dir("readme")
    inputs.file(readme)
    outputs.dir(directory)
    doLast {
        val lines = readme.readLines()
        val packages = lines.mapNotNull { Regex("import ([\\w.]+\\.)(\\w+);").matchEntire(it)?.destructured }
            .associate { (packageName, type) -> type to packageName }
        // A sample can use these names, the variables of the first sample, and those of the samples before it in
        // its section.
        var shared = mapOf(
            "path" to "String",
            "yourHostnameVerifier" to "javax.net.ssl.HostnameVerifier",
            "yourProxy" to "java.net.Proxy",
            "yourSSLSocketFactory" to "javax.net.ssl.SSLSocketFactory",
            "yourTrustManager" to "javax.net.ssl.X509TrustManager",
        )
        var variables = shared
        directory.get().asFile.deleteRecursively()
        directory.get().asFile.mkdirs()
        lines.forEachIndexed { fence, line ->
            if (line.startsWith("## ")) variables = shared
            if (line != "```java") return@forEachIndexed

            val sample = lines.drop(fence + 1).takeWhile { it != "```" }
            val imports = sample.indexOfLast { it.startsWith("import ") } + 1
            val className = "ReadmeLine${fence + 2}"
            val fields = variables.map { (variable, type) -> "$type $variable;" }.joinToString(" ")
            val source = List(fence + 1) { "" } + sample.take(imports) +
                "class $className { static class MyClass {} $fields void sample() { ${sample[imports]}" +
                sample.drop(imports + 1) + "}}"
            directory.get().file("$className.java").asFile.writeText(source.joinToString("\n"))

            variables += sample
                .mapNotNull { Regex("([A-Z][\\w<>, ]*) (\\w+) = .*").matchEntire(it)?.destructured }
                .associate { (type, variable) ->
                    variable to Regex("\\w+").replace(type) { packages[it.value].orEmpty() + it.value }
                }
            if ("client" !in shared) shared = variables
        }
    }
}
val readmeSourceSet = sourceSets.create("readme") { java.srcDir(readmeSamples) }
configurations[readmeSourceSet.implementationConfigurationName]
    .extendsFrom(configurations.implementation.get())
tasks.named<JavaCompile>(readmeSourceSet.compileJavaTaskName) {
    options.release.set(8)
    // `javac` warns that Java 8 is an old target.
    options.compilerArgs.add("-Xlint:-options")
}
tasks.check { dependsOn(readmeSourceSet.classesTaskName) }

application {
    // Use `./gradlew :dodo-payments-java-example:run` to run `Main`
    // Use `./gradlew :dodo-payments-java-example:run -Pexample=Something` to run `SomethingExample`
    mainClass = "com.dodopayments.api.example.${
        if (project.hasProperty("example"))
            "${project.property("example")}Example"
        else
            "Main"
    }"
}
