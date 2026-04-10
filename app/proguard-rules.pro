# Модели
-keep class com.tudu.android.mylist.model.** { *; }

# Room
-keep class * extends androidx.room.RoomDatabase
-keep @androidx.room.Entity class *
-keep @androidx.room.Dao class *
-dontwarn androidx.room.**

# Hilt / Dagger
-keep class dagger.** { *; }
-keep class javax.inject.** { *; }
-keep class * extends dagger.hilt.android.internal.managers.ActivityComponentManager
-dontwarn dagger.**

# Kotlin
-keep class kotlin.** { *; }
-keep class kotlinx.** { *; }
-dontwarn kotlin.**
-dontwarn kotlinx.**

# Coroutines
-keepnames class kotlinx.coroutines.internal.MainDispatcherFactory
-keepnames class kotlinx.coroutines.CoroutineExceptionHandler

# Retrofit / OkHttp
-keep class retrofit2.** { *; }
-keep class okhttp3.** { *; }
-dontwarn retrofit2.**
-dontwarn okhttp3.**

# Protobuf
-keep class com.google.protobuf.** { *; }
-dontwarn com.google.protobuf.**

# Firebase
-keep class com.google.firebase.** { *; }
-dontwarn com.google.firebase.**

# Compose
-dontwarn androidx.compose.**

# Общее
-keepattributes *Annotation*
-keepattributes SourceFile,LineNumberTable
-keep public class * extends java.lang.Exception

# Настройки языка и темы
-keep class com.tudu.android.mylist.features.localized.** { *; }
-keep class com.tudu.android.mylist.features.setting.** { *; }
-keep class com.tudu.android.mylist.features.theme.** { *; }
-keep class com.tudu.android.mylist.foundation.theme.** { *; }

# DataStore (хранение настроек)
-keep class androidx.datastore.** { *; }
-dontwarn androidx.datastore.**

# AppCompat (смена языка)
-keep class androidx.appcompat.** { *; }
-dontwarn androidx.appcompat.**

# Locale / Language
-keep class androidx.core.os.LocaleListCompat { *; }
-keep class androidx.appcompat.app.AppCompatDelegate { *; }

# Protobuf - критично для DataStore
-keepclassmembers class * extends com.google.protobuf.GeneratedMessageLite {
    <fields>;
}
-keep class * extends com.google.protobuf.GeneratedMessageLite {
    *;
}
-keepclassmembers class * extends com.google.protobuf.GeneratedMessageLite$ExtendableMessage {
    <fields>;
}
-keep,allowobfuscation class com.google.protobuf.** {
    *;
}