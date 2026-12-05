pluginManagement {
  plugins {
    id("net.fabricmc.fabric-loom-remap") version "1.17.21"
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
  }

  repositories {
    maven("https://maven.fabricmc.net") {
      name = "FabricMC"
    }
    gradlePluginPortal()
  }
}

plugins {
  id("org.gradle.toolchains.foojay-resolver-convention")
}
