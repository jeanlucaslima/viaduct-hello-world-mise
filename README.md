# `viaduct-hello-world-mise`

> Minimal **Viaduct + Kotlin GraphQL** application that:
>
> * uses **mise** to manage Java + Gradle toolchains,
> * uses **Gradle wrapper** (8.7),
> * runs on **Java 17**,
> * has **zero global dependencies**.

🎯 Goal: run this and see `"Hello, World!"` resolved via Viaduct.

---

## ✅ What this repo demonstrates

| Concept                                  | Included |
| ---------------------------------------- | :------: |
| Viaduct resolver-based schema            |     ✅    |
| Kotlin CLI app                           |     ✅    |
| Gradle wrapper (no system Gradle needed) |     ✅    |
| Java 17 toolchain via mise               |     ✅    |
| Version catalogs (`libs.versions.toml`)  |     ✅    |
| No SNAPSHOT or unstable versions         |     ✅    |

---

## 🧱 Prerequisites

* macOS / Linux
* `brew install mise` (or see [https://mise.jdx.dev/installing](https://mise.jdx.dev/installing))

---

## 🚀 Setup (copy/paste)

> Pin toolchains **to this project directory**.

```sh
mise local java@temurin-17
mise local gradle@8.7

# Required: allow mise to use this config
mise trust
```

Verify:

```sh
java -version
gradle --version
```

---

## 🏗️ Build + Run

```sh
./gradlew clean build
./gradlew -q run --args="'{ greeting author }'"
```

Result:

```json
{
  "data": {
    "greeting": "Hello, World!",
    "author": "Brian Kernighan"
  }
}
```

---

## 🧩 Project structure

```
viaduct-hello-world-mise/
  ├─ gradle/libs.versions.toml     # version catalog (Viaduct/Kotlin/Deps)
  ├─ build.gradle.kts              # kotlin + viaduct config
  ├─ settings.gradle.kts
  ├─ mise.toml                     # toolchain pinned to the project
  ├─ gradlew / gradlew.bat         # gradle wrapper
  ├─ src/
  │   ├─ main/viaduct/schema/
  │   │   └─ schema.graphqls       # GraphQL schema w/ @resolver
  │   └─ main/kotlin/com/example/viadapp/
  │       ├─ ViaductApplication.kt # main app
  │       └─ resolvers/
  │           └─ HelloWorldResolvers.kt
```

---

## 🔧 Key Files

### `gradle/libs.versions.toml`

```toml
[versions]
viaduct = "0.8.0"
kotlin = "1.9.24"
logback = "1.3.7"
coroutines = "1.5.2"
jackson = "2.9.10"
junit = "5.9.2"

[plugins]
viaduct-application = { id="com.airbnb.viaduct.application-gradle-plugin", version.ref="viaduct" }
viaduct-module      = { id="com.airbnb.viaduct.module-gradle-plugin",      version.ref="viaduct" }
```

### `build.gradle.kts`

```kotlin
java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(17))
    }
}
```

---

## 🛠 Troubleshooting

### ❌ `No matching Java installation` / `toolchains not configured`

You need Java 17:

```sh
mise local java@temurin-17
mise trust
```

### ❌ `Config files are not trusted`

mise requires you to explicitly trust the directory:

```sh
mise trust
```

### ❌ You accidentally upgraded Gradle to 9.x

Viaduct 0.8.0 is not Gradle 9-compatible.
Generate wrapper again:

```sh
./gradlew wrapper --gradle-version 8.7
```

---

## 🧠 Why mise + wrapper?

* `mise` **pins** Java + Gradle to the project (not to the system)
* The Gradle wrapper uses the version from `mise`
* No global installs, no polluted environment

> Contributors clone and run immediately.

---

## ⭐️ If this saved you time

Give the repo a star, it helps surface Viaduct to other developers.
