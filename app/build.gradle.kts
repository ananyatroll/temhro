import com.android.build.api.variant.BuildConfigField
import java.security.SecureRandom
import java.util.zip.GZIPOutputStream
import javax.crypto.Cipher
import javax.crypto.CipherOutputStream
import javax.crypto.spec.IvParameterSpec
import javax.crypto.spec.SecretKeySpec

plugins {
  alias(libs.plugins.android.application)
  alias(libs.plugins.kotlin.compose)
  alias(libs.plugins.google.devtools.ksp)
  alias(libs.plugins.roborazzi)
}

android {
  namespace = "com.example"
  compileSdk { version = release(36) { minorApiLevel = 1 } }

  defaultConfig {
    applicationId = "com.aistudio.tinat.studyapp"
    minSdk = 24
    targetSdk = 36
    versionCode = 26
    versionName = "3.5"

    testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
  }

  signingConfigs {
    create("release") {
      val keystorePath = System.getenv("KEYSTORE_PATH") ?: "${rootDir}/my-upload-key.jks"
      storeFile = file(keystorePath)
      storePassword = System.getenv("STORE_PASSWORD")
      keyAlias = "upload"
      keyPassword = System.getenv("KEY_PASSWORD")
    }
    create("debugConfig") {
      storeFile = file("${rootDir}/debug.keystore")
      storePassword = "android"
      keyAlias = "androiddebugkey"
      keyPassword = "android"
    }
  }

  buildTypes {
    release {
      isMinifyEnabled = true
      isShrinkResources = true
      proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
      signingConfig = signingConfigs.getByName("release")
    }
    debug {
      signingConfig = signingConfigs.getByName("debugConfig")
    }
  }
  compileOptions {
    sourceCompatibility = JavaVersion.VERSION_11
    targetCompatibility = JavaVersion.VERSION_11
    // The calendar uses java.time, which Android 7 does not have
    isCoreLibraryDesugaringEnabled = true
  }
  buildFeatures {
    compose = true
    buildConfig = true
  }
  androidResources {
    // Only the locked copies (.enc) go into the app
    ignoreAssetsPatterns.add("!*.json")
  }
  testOptions { unitTests { isIncludeAndroidResources = true } }
}

androidComponents {
  onVariants { variant ->
    // This repository can be read by others, so a release makes a new key each time and no key is ever saved here
    fun part() = ByteArray(32).also { if (variant.buildType == "release") SecureRandom().nextBytes(it) }.joinToString("") { "%02x".format(it) }
    val a = part()
    val b = part()
    variant.buildConfigFields?.put("PART_A", BuildConfigField("String", "\"$a\"", null))
    variant.buildConfigFields?.put("PART_B", BuildConfigField("String", "\"$b\"", null))
    val lock = tasks.register<LockContentTask>("lock${variant.name.replaceFirstChar(Char::uppercase)}Content") {
      partA.set(a)
      partB.set(b)
      assets.set(layout.projectDirectory.dir("src/main/assets"))
    }
    variant.sources.assets?.addGeneratedSourceDirectory(lock, LockContentTask::locked)
  }
}

// Some unused dependencies are commented out below instead of being removed.
// This makes it easy to add them back in the future if needed.
dependencies {
  // The last versions that need nothing newer than Android 7; they read .doc, .ppt and .xls
  implementation("org.apache.poi:poi:3.17")
  implementation("org.apache.poi:poi-scratchpad:3.17")
  // Google's camera library, for the scanner
  implementation("androidx.camera:camera-camera2:1.6.2")
  implementation("androidx.camera:camera-lifecycle:1.6.2")
  implementation("androidx.camera:camera-view:1.6.2")
  implementation("androidx.exifinterface:exifinterface:1.4.2")
  coreLibraryDesugaring("com.android.tools:desugar_jdk_libs:2.1.5")
  implementation(platform(libs.androidx.compose.bom))
  // implementation(platform(libs.firebase.bom))
  // implementation(libs.accompanist.permissions)
  implementation(libs.androidx.activity.compose)
  implementation(libs.androidx.compose.material.icons.core)
  implementation(libs.androidx.compose.material.icons.extended)
  implementation(libs.androidx.compose.material3)
  implementation(libs.androidx.compose.ui)
  implementation(libs.androidx.compose.ui.graphics)
  implementation(libs.androidx.compose.ui.text.google.fonts)
  implementation(libs.androidx.compose.ui.tooling.preview)
  implementation(libs.androidx.core.ktx)
  // implementation(libs.androidx.datastore.preferences)
  implementation(libs.androidx.lifecycle.runtime.compose)
  implementation(libs.androidx.lifecycle.runtime.ktx)
  implementation(libs.androidx.lifecycle.viewmodel.compose)
  implementation(libs.androidx.room.ktx)
  implementation(libs.androidx.room.runtime)
  // implementation(libs.coil.compose)
  implementation(libs.converter.moshi)
  // implementation(libs.firebase.ai)
  implementation(libs.kotlinx.coroutines.android)
  implementation(libs.kotlinx.coroutines.core)
  implementation(libs.moshi)
  implementation(libs.okhttp)
  // implementation(libs.play.services.location)
  implementation(libs.retrofit)
  implementation(libs.play.services.ads)
  testImplementation(libs.androidx.compose.ui.test.junit4)
  testImplementation(libs.androidx.core)
  testImplementation(libs.androidx.junit)
  testImplementation(libs.junit)
  testImplementation(libs.kotlinx.coroutines.test)
  testImplementation(libs.robolectric)
  testImplementation(libs.roborazzi)
  testImplementation(libs.roborazzi.compose)
  testImplementation(libs.roborazzi.junit.rule)
  androidTestImplementation(platform(libs.androidx.compose.bom))
  androidTestImplementation(libs.androidx.compose.ui.test.junit4)
  androidTestImplementation(libs.androidx.espresso.core)
  androidTestImplementation(libs.androidx.junit)
  androidTestImplementation(libs.androidx.runner)
  debugImplementation(libs.androidx.compose.ui.test.manifest)
  debugImplementation(libs.androidx.compose.ui.tooling)
  "ksp"(libs.androidx.room.compiler)
  "ksp"(libs.moshi.kotlin.codegen)
}

/** Locks the lessons for the app file. SecureAssets.kt opens them again. */
abstract class LockContentTask : DefaultTask() {
  @get:Input abstract val partA: Property<String>
  @get:Input abstract val partB: Property<String>
  @get:InputDirectory @get:PathSensitive(PathSensitivity.RELATIVE) abstract val assets: DirectoryProperty
  @get:OutputDirectory abstract val locked: DirectoryProperty

  @TaskAction
  fun lock() {
    fun bytes(hex: String) = hex.chunked(2).map { it.toInt(16) }
    val key = SecretKeySpec(bytes(partA.get()).zip(bytes(partB.get())) { a, b -> (a xor b).toByte() }.toByteArray(), "AES")
    val from = assets.get().asFile
    val to = locked.get().asFile
    to.deleteRecursively()
    from.walkTopDown().filter { it.extension == "json" }.forEach { file ->
      val start = ByteArray(16).also(SecureRandom()::nextBytes)
      val cipher = Cipher.getInstance("AES/CTR/NoPadding").apply { init(Cipher.ENCRYPT_MODE, key, IvParameterSpec(start)) }
      val out = to.resolve(file.relativeTo(from).path + ".enc").apply { parentFile.mkdirs() }.outputStream()
      out.write(start)
      // Locked bytes cannot be made smaller, so they are zipped first
      GZIPOutputStream(CipherOutputStream(out, cipher)).use { zip -> file.inputStream().use { it.copyTo(zip) } }
    }
  }
}
