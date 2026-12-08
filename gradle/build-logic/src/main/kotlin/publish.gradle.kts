plugins {
    id("java")
    id("maven-publish")
    id("signing")
    id("io.github.hfhbd.mavencentral")
    id("dev.sigstore.sign")
}

java {
    withSourcesJar()
    withJavadocJar()
}

publishing {
    publications.register<MavenPublication>("maven") {
        from(components["java"])
    }
    publications.withType<MavenPublication>().configureEach {
        pom {
            name = "app.softwork Oracle JDBC Driver and SqlDelight Dialect"
            description = "A Oracle JDBC driver including support for SqlDelight"
            url = "https://github.com/hfhbd/sqldelight-oracle-dialect"
            licenses {
                license {
                    name = "Apache-2.0"
                    url = "https://www.apache.org/licenses/LICENSE-2.0.txt"
                }
            }
            developers {
                developer {
                    id = "hfhbd"
                    name = "Philip Wedemann"
                    email = "mybztg+mavencentral@icloud.com"
                }
            }
            scm {
                connection = "scm:git://github.com/hfhbd/sqldelight-oracle-dialect.git"
                developerConnection = "scm:git://github.com/hfhbd/sqldelight-oracle-dialect.git"
                url = "https://github.com/hfhbd/sqldelight-oracle-dialect"
            }
        }
    }
}

signing {
    useInMemoryPgpKeys(
        providers.gradleProperty("signingKey").orNull,
        providers.gradleProperty("signingPassword").orNull,
    )
    isRequired = providers.gradleProperty("signingKey").isPresent
    sign(publishing.publications)
}
