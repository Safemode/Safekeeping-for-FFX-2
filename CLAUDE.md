# Safekeeping for FFX-2

Android checklist app for Final Fantasy X-2 (original PS2 and International / HD Remaster). Sister app
to Safekeeping for FFX, and meant to look and behave the same way.

## Build
./gradlew assembleDebug

## Release
Release builds are shrunk and optimized by R8 but not obfuscated (`-dontobfuscate` in
`app/proguard-rules.pro`), so crash logs show real class and method names. Every signed release build
(Android Studio's "Generate Signed Bundle / APK") writes
`release-mappings/safekeeping-for-ffx-2-<version>-mapping.zip`. That folder is gitignored, so keep a
backup: a crash log can only be retraced to exact lines with the mapping from its own build.

## Run Tests
./gradlew test

## Stack
- Kotlin
- Jetpack Compose
- MVVM Architecture
- Manual dependency injection via `di/AppContainer.kt` (no Hilt/Dagger)
- Room for ticks and stars, DataStore for settings

## Data
Every list is a Kotlin object in `data/reference/`, registered once in `drawerLayout`
(`ui/navigation/Ffx2Destination.kt`). Home, search, Favorites, the Missables Timeline and the drawer
counts all follow from that.

- Item ids and progress keys are database keys, frozen in `app/src/test/frozen-ids`. After adding data,
  run `./gradlew test -PupdateFrozenIds` to append the new ids. A frozen id that disappears means saved
  progress would be orphaned - don't just delete the line.
- `StoryCompletion` carries what each scene is worth in tenths of a percent. The totals must stay at
  exactly 100.0% (Youth League) and 99.4% (New Yevon); `StoryCompletionTest` checks this per chapter.
- `Walkthrough` repeats facts from the other lists. If one of them is corrected, check its steps too.
- Entries only the International / HD version has set `requiresInternational`. Anything that shows or
  counts a list goes through `ChecklistCategory.forPlaythrough` so totals agree everywhere.
- Check game facts against a reliable guide. Write descriptions in our own words, never copied text.
- Text is plain ASCII: straight quotes and hyphens. `ReferenceDataTest` enforces it.

## Conventions
- All UI in Compose, no XML layouts
- ViewModels should not reference Android framework classes directly
- Use StateFlow for UI state
