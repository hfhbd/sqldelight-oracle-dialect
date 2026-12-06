plugins {
    id("io.github.hfhbd.mavencentral.upload")
}

mavenCentral {
    dependencies {
        publishToMavenCentral(projects.sqldelightOracleDialect)
    }
}
