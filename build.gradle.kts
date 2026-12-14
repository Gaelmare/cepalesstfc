plugins {
    idea
    id("net.neoforged.moddev") version "2.0.107"
}

java.toolchain.languageVersion = JavaLanguageVersion.of(21)

val modId = property("mod_id") as String
val modVersion = property("mod_version") as String

base {
    archivesName = modId
    version = modVersion
    group = property("mod_group_id") as String
}

val metadataProps = listOf(
    "mod_id", "mod_name", "mod_version", "mod_license", "mod_authors", "mod_description",
    "minecraft_version", "tfc_version_range"
).associateWith { property(it) as String }

val generateModMetadata = tasks.register<ProcessResources>("generateModMetadata") {
    val props = metadataProps
    inputs.properties(props)
    expand(props)
    from("src/main/templates")
    into(layout.buildDirectory.dir("generated/sources/modMetadata"))
}

sourceSets.main {
    resources.srcDir(generateModMetadata)
}

neoForge {
    version = property("neo_version") as String

    parchment {
        minecraftVersion = property("parchment_minecraft_version") as String
        mappingsVersion = property("parchment_mappings_version") as String
    }

    runs {
        register("client") {
            client()
            gameDirectory = file("run/client")
        }
    }

    mods {
        register(modId) {
            sourceSet(sourceSets.main.get())
        }
    }

    ideSyncTask(generateModMetadata)
}

tasks.jar {
    manifest.attributes["Implementation-Version"] = project.version
}
