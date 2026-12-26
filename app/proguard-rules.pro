# Add project specific ProGuard rules here.
# You can control the set of applied configuration files using the
# proguardFiles setting in build.gradle.
#
# For more details, see
#   http://developer.android.com/guide/developing/tools/proguard.html

# If your project uses WebView with JS, uncomment the following
# and specify the fully qualified class name to the JavaScript interface
# class:
#-keepclassmembers class fqcn.of.javascript.interface.for.webview {
#   public *;
#}

# Uncomment this to preserve the line number information for
# debugging stack traces.
-keepattributes SourceFile,LineNumberTable

# If you keep the line number information, uncomment this to
# hide the original source file name.
-renamesourcefileattribute SourceFile

# Optional TLS providers that OkHttp looks up at runtime; Android does not ship them.
-dontwarn org.bouncycastle.jsse.**
-dontwarn org.conscrypt.**
-dontwarn org.openjsse.**

# The released app writes no working notes to the phone's log
-assumenosideeffects class android.util.Log {
    public static int d(...);
    public static int v(...);
}

# The reader of old Office files looks up its records and passwords by name; the desktop drawing it can also do is never used
-keep class org.apache.poi.hssf.record.** { *; }
-keep class org.apache.poi.ddf.** { *; }
-keep class org.apache.poi.poifs.crypt.** { *; }
# It also finds its own tables next to its classes, so those may not get another name
-keepnames class org.apache.poi.**
-dontwarn java.awt.**
-dontwarn javax.imageio.**
-dontwarn org.apache.poi.**
