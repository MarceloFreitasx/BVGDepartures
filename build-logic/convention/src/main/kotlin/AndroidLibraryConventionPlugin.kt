import com.android.build.api.dsl.LibraryExtension
import dev.marcelofreitas.bvg.buildlogic.configureKotlinAndroid
import dev.marcelofreitas.bvg.buildlogic.defaultNamespace
import dev.marcelofreitas.bvg.buildlogic.libs
import dev.marcelofreitas.bvg.buildlogic.library
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies

/** Any Android library module (`:core:*`, `:feature:*`). Namespace is derived from the module path. */
class AndroidLibraryConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        pluginManager.apply("com.android.library")

        extensions.configure<LibraryExtension> {
            configureKotlinAndroid(this)
            if (namespace == null) namespace = defaultNamespace
            defaultConfig.testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        }

        dependencies {
            add("testImplementation", libs.library("junit"))
            add("testImplementation", libs.library("kotlinx-coroutines-test"))
            add("testImplementation", libs.library("turbine"))
        }
    }
}
