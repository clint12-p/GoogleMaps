# Walkthrough - Parked Car Location App

I have successfully developed the Parked Car Locator app using Google Maps, Location Services, Runtime Permissions, and SharedPreferences.

## Changes Made

### 1. Dependencies & Manifest
- **[build.gradle.kts](file:///C:/Users/Clint/AndroidStudioProjects/GoogleMaps/app/build.gradle.kts)**: Added `play-services-maps` and `play-services-location` dependencies.
- **[AndroidManifest.xml](file:///C:/Users/Clint/AndroidStudioProjects/GoogleMaps/app/src/main/AndroidManifest.xml)**: Added `ACCESS_FINE_LOCATION` and `ACCESS_COARSE_LOCATION` permissions and Google Maps API key meta-data.
- **[google_maps_api.xml](file:///C:/Users/Clint/AndroidStudioProjects/GoogleMaps/app/src/main/res/values/google_maps_api.xml)**: Created resource file for the Google Maps API key.

### 2. UI Layout & Assets
- **[activity_main.xml](file:///C:/Users/Clint/AndroidStudioProjects/GoogleMaps/app/src/main/res/layout/activity_main.xml)**: Configured a `SupportMapFragment` occupying the screen above an "I'm parked here" `Button` at the bottom.
- **[ic_car.xml](file:///C:/Users/Clint/AndroidStudioProjects/GoogleMaps/app/src/main/res/drawable/ic_car.xml)**: Created a vector drawable representing a car icon for the parked car pin.

### 3. MainActivity Implementation
- **[MainActivity.kt](file:///C:/Users/Clint/AndroidStudioProjects/GoogleMaps/app/src/main/java/com/example/googlemaps/MainActivity.kt)**:
  - Implemented `OnMapReadyCallback` to initialize the Google Map.
  - Added runtime permission handling with an informative rationale dialog (`AlertDialog`) for location access.
  - Integrated `FusedLocationProviderClient` to retrieve the user's current location.
  - Implemented the "I'm parked here" button click listener to update and display the car marker at the current location.
  - Implemented bonus SharedPreferences storage (`saveLocation`) and restoration (`restoreLocation`) so the car's parked location persists across app restarts.

## Verification Results

### Automated Build
- Ran Gradle build (`app:assembleDebug`) successfully with `BUILD SUCCESSFUL`.
