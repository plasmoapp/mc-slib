plugins {
    id("dev.kikugie.stonecutter")
}
stonecutter active "1.21-fabric"

stonecutter parameters {
    constants.match(node.metadata.project.substringAfterLast('-'), "fabric", "neoforge")
}

allprojects {
    repositories {
        mavenCentral()
        mavenLocal()
        maven("https://maven.neoforged.net/releases")
        maven("https://prmaven.neoforged.net/NeoForge/pr3748") {
            content {
                includeModule("net.neoforged", "neoforge")
            }
        }
        maven("https://maven.fabricmc.net/")
    }
}
