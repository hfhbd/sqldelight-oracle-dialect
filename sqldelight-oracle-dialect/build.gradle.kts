plugins {
    kotlin("jvm")
    id("app.cash.grammarkit-composer")
    id("app.cash.licensee")
    id("publish")
    id("repos")
    id("java-test-fixtures")
    id("io.github.hfhbd.mavencentral")
}

kotlin {
    jvmToolchain(17)
    explicitApi()
}

dependencies {
    api(libs.sqldelight.dialect)
    compileOnly(libs.sqldelight.compilerEnv)
}

testing {
    suites.named("test", JvmTestSuite::class) {
        useKotlinTest()

        dependencies {
            implementation(libs.sqldelight.compilerEnv)
            implementation(testFixtures(libs.sql.psi))
        }
    }
}

grammarKit {
    intellijRelease = libs.versions.idea
}

licensee {
    allow("Apache-2.0")
}
