# --- Readable crash logs ---
# Shrink and optimize, but don't rename classes and methods. Obfuscation protects nothing
# here, and without it a crash log names the real class and method instead of a.b.c.
#
# What still needs that build's mapping.txt (archived in release-mappings/): R8 renumbers lines and
# replaces the file name with an r8-map-id-<hash> that identifies the build, and it inlines small
# methods, so a frame can point at the caller. Retracing with the mapping turns those back into exact
# source lines; without it the class and method are usually enough to find the problem.
-dontobfuscate
# Line tables and the file attribute, so retrace has something to map back from.
-keepattributes SourceFile,LineNumberTable

# --- Moshi ---
# Moshi and Room ship their own consumer rules, and all JSON models use @JsonClass(generateAdapter
# = true), so R8 keeps the generated *JsonAdapter classes. These keeps are belt-and-braces for the
# model data classes parsed from the bundled JSON / backup files, whose members are only touched
# through the generated adapters and so could otherwise look unused to R8.
-keep,allowobfuscation @com.squareup.moshi.JsonClass class * { *; }
-keepclassmembers class com.safemode.safekeepingforffx2.data.backup.** { <fields>; }
-keepclassmembers class com.safemode.safekeepingforffx2.data.reference.** { <fields>; }
