import com.android.build.api.dsl.ApplicationExtension
import dev.marcelofreitas.bvg.buildlogic.configureAndroidCompose
import dev.marcelofreitas.bvg.buildlogic.configureKotlinAndroid
import dev.marcelofreitas.bvg.buildlogic.libs
import dev.marcelofreitas.bvg.buildlogic.version
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure

/** The `:app` module: Android application with Compose. */
class AndroidApplicationConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        pluginManager.apply("com.android.application")

        extensions.configure<ApplicationExtension> {
            configureKotlinAndroid(this)
            configureAndroidCompose(this)
            defaultConfig.targetSdk = libs.version("targetSdk").toInt()
        }
    }
}
