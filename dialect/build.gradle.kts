plugins {
    kotlin("jvm")
    id("app.cash.grammarkit-composer")
    id("app.cash.licensee")
    id("publish")
    id("repos")
    id("java-test-fixtures")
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

// https://github.com/sqldelight/Grammar-Kit-Composer/pull/283
tasks.named("generateio_github_hfhbd_sqldelight_oracledialect_grammar_oracleParser",org.jetbrains.grammarkit.tasks.GenerateParserTask::class) {
    systemProperty("idea.config.path", "some/non/existent/path")
}
