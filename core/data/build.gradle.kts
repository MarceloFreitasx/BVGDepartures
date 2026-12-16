plugins {
    alias(libs.plugins.bvg.android.library)
    alias(libs.plugins.bvg.hilt)
}

dependencies {
    implementation(projects.core.network)
    implementation(projects.core.database)
}
