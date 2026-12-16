import com.android.build.api.dsl.LibraryExtension
import dev.marcelofreitas.bvg.buildlogic.configureAndroidCompose
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure

/** Android library that contains Compose UI (e.g. `:core:designsystem`). */
class AndroidLibraryComposeConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        pluginManager.apply("bvg.android.library")

        extensions.configure<LibraryExtension> {
            configureAndroidCompose(this)
        }
    }
}
