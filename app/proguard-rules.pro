# Add project specific ProGuard rules here.
# By default, the flags in this file are appended to flags specified
# in getDefaultProguardFile("proguard-android-optimize.txt").

# Keep Moshi models and annotated classes
-keepclassmembers class * {
    @com.squareup.moshi.Json <fields>;
}
