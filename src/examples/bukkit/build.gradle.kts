plugins {
    `paper-plugin`
}

dependencies {
    api(project(":triumph-cmds-bukkit"))
}

tasks {
    runPaper.folia.registerTask()

    runServer {
        jvmArgs("-Dnet.kyori.ansi.colorLevel=truecolor")
        jvmArgs("-Dcom.mojang.eula.agree=true")

        defaultCharacterEncoding = Charsets.UTF_8.name()

        minecraftVersion(libs.versions.minecraft.get())
    }

    shadowJar {
        dependsOn(project(":triumph-cmds-bukkit").tasks.shadowJar)
    }
}