package dev.marcelofreitas.bvg.buildlogic

import org.gradle.api.Project
import org.gradle.api.artifacts.VersionCatalog
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.getByType

val Project.libs: VersionCatalog
    get() = extensions.getByType<VersionCatalogsExtension>().named("libs")

fun VersionCatalog.version(alias: String): String =
    findVersion(alias).get().requiredVersion

fun VersionCatalog.library(alias: String) = findLibrary(alias).get()

/** `:core:network` -> `dev.marcelofreitas.bvg.core.network` */
val Project.defaultNamespace: String
    get() = "dev.marcelofreitas.bvg" + path.replace(':', '.')
