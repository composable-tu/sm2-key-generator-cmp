import org.jetbrains.compose.desktop.application.dsl.TargetFormat

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
}

kotlin {
    jvm("desktop")
    
    sourceSets {
        val desktopMain by getting
        
        commonMain.dependencies {
            implementation(compose.runtime)
            implementation(compose.foundation)
            implementation(compose.material3)
            implementation(compose.material3AdaptiveNavigationSuite)
            implementation(compose.materialIconsExtended)
            implementation(compose.ui)
            implementation(compose.components.resources)
            implementation(compose.components.uiToolingPreview)
            implementation(libs.androidx.lifecycle.viewmodel)
            implementation(libs.androidx.lifecycle.runtime.compose)
            implementation("com.tencent.kona:kona-crypto:1.0.18")
            implementation("com.tencent.kona:kona-provider:1.0.18")
        }
        desktopMain.dependencies {
            implementation(compose.desktop.currentOs)
            implementation(libs.kotlinx.coroutines.swing)
        }
    }
}

compose.desktop {
    application {
        mainClass = "org.lumina.sm2keygen.MainKt"
        buildTypes.release.proguard {
            version.set("7.7.0")
            configurationFiles.from(project.file("/src/resources/proguard-rules.pro"))
        }
        nativeDistributions {
            targetFormats(TargetFormat.Dmg, TargetFormat.Deb, TargetFormat.Exe)
            packageName = "SM2 Key Generator"
            packageVersion = "1.0.0"
            description = "中国商密 SM2 密钥对随机生成器"
            copyright = "Copyright © 2025 LuminaPJ"
            vendor = "LuminaPJ"
            windows {
                iconFile.set(project.file("/src/resources/icon.ico"))
            }
        }
    }
}
