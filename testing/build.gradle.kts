plugins {
    kotlin("jvm")
    id("app.cash.sqldelight")
}

kotlin.jvmToolchain(8)

dependencies {
    implementation(libs.sqldelight.jdbcDriver)
}

testing {
    suites {
        named("test", JvmTestSuite::class) {
            useKotlinTest()

            dependencies {
                implementation(libs.testcontainers)
                implementation(libs.oracle.driver)
                runtimeOnly(libs.logback)
            }
        }
    }
}

sqldelight {
    databases.register("TestingDB") {
        dialect(projects.sqldelightOracleDialect)
        packageName = "io.github.hfhbd.sqldelight.oracledialect"
    }
}
