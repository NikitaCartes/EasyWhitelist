plugins {
    id("dev.kikugie.stonecutter")
    id("me.modmuss50.mod-publish-plugin") version "2.2.0"
}
stonecutter active "26.4-fabric"

stonecutter parameters {
    val loader = current.project.substringAfterLast('-')
    constants.match(loader, "fabric", "neoforge", "forge")

    // Forge 1.20.1 shares the NeoForge code with different loader packages.
    replacements.string(loader == "forge") {
        replace("net.neoforged.neoforge.common.NeoForge", "net.minecraftforge.common.MinecraftForge")
        replace("net.neoforged.neoforge.event.RegisterCommandsEvent", "net.minecraftforge.event.RegisterCommandsEvent")
        replace("net.neoforged.fml.common.Mod", "net.minecraftforge.fml.common.Mod")
        replace("net.neoforged.fml.loading.FMLPaths", "net.minecraftforge.fml.loading.FMLPaths")
        replace("net.neoforged.fml.ModList", "net.minecraftforge.fml.ModList")
        replace("NeoForge.EVENT_BUS", "MinecraftForge.EVENT_BUS")
    }

    // <1.21.9: NameAndId -> com.mojang.authlib.GameProfile.
    replacements.string(current.parsed < "1.21.9", "!name_and_id") {
        replace("import net.minecraft.server.players.NameAndId;", "import com.mojang.authlib.GameProfile;")
        replace("net/minecraft/server/players/NameAndId;", "com/mojang/authlib/GameProfile;")
        replace("NameAndId ", "GameProfile ")
        replace("<NameAndId>", "<GameProfile>")
        replace(".name()", ".getName()")
        replace("new NameAndId(UUIDUtil.createOfflinePlayerUUID(name), name)", "new GameProfile(UUIDUtil.createOfflinePlayerUUID(name), name)")
    }
}

stonecutter.tasks {
    order("publishMods")
}

tasks.register<Delete>("cleanCollectedJars") {
    delete(layout.buildDirectory.dir("libs"))
}

// One GitHub release for the whole matrix: this task creates it, the nodes upload into it.
publishMods {
    val githubToken = System.getenv("GITHUB_TOKEN") ?: ""
    val modVersion = findProperty("mod_version")?.toString()
        ?: file("stonecutter.properties.toml").readLines()
            .first { it.trim().startsWith("mod_version") }
            .substringAfter('=').trim().trim('"')

    dryRun = githubToken.isEmpty()
    version = modVersion
    displayName = modVersion
    changelog = rootProject.file("RELEASE_NOTE.md").readText()
    type = STABLE

    github {
        accessToken = githubToken
        repository = "NikitaCartes/EasyWhitelist"
        commitish = "master"
        tagName = modVersion
        allowEmptyFiles = true
    }
}
