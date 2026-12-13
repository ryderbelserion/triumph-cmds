plugins {
    `config-publish`
    `paper-plugin`
}

dependencies {
    api(project(":triumph-cmds-core"))
}

tasks {
    shadowJar {
        dependsOn(project(":triumph-cmds-core").tasks.shadowJar)
    }
}