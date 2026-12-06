# Module sqldelight-oracle-dialect

An Oracle dialect for SqlDelight using JDBC.

- [Source code](https://github.com/hfhbd/sqldelight-oracle-dialect)

## Install

This package is uploaded to MavenCentral and supports the JVM.


````kotlin
plugins {
    kotlin("jvm")
    id("app.cash.sqldelight")
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("app.cash.sqldelight:jdbc-driver")
    implementation("com.oracle.database.jdbc:ojdbc8")
}

sqldelight {
    databases.register("OracleDatabase") {
        dialect("io.github.hfhbd.sqldelight-oracle:dialect:LATEST")
    }
}
````

## License

Apache 2
