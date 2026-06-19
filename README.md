*This is my first Android app, developed as part of my Software Development course.*

# GreenCycle

GreenCycle is an Android app designed to help users adopt more sustainable habits. It provides educational content about waste management, a CO₂ footprint calculator, recycling location finder, and practical tips to reduce everyday waste.

## Features

| Screen | Description |
|--------|-------------|
| **Home** | Central hub with quick-access buttons to all main sections |
| **What Happens to My Waste?** | Video explaining the journey of plastic waste |
| **Waste Guide** | Educational content split into three categories: General, Recycling, and Composting |
| **Recycling Locations** | Embedded WebView loading [MyWaste.ie](https://mywaste.ie) to find nearby recycling drop-off points |
| **Reduce Your Waste** | Tips and videos on reducing plastic use and composting at home |
| **CO₂ Calculator** | Estimates monthly carbon emissions from car use, electricity, and flights — with personalised reduction tips |

## Screenshots

> _Add screenshots of the main screens here._

## Tech Stack

- **Language:** Java
- **Min SDK:** 24 (Android 7.0 Nougat)
- **Target SDK:** 36
- **UI:** Material Design 3, BottomNavigationView, EdgeToEdge
- **Video playback:** `VideoView` with `MediaController` (local MP4 files)
- **Web content:** `WebView` with JavaScript enabled
- **Dependencies:**
  - AndroidX AppCompat, Material, ConstraintLayout, Fragment
  - Android YouTube Player (`com.pierfrancescosoffritti.androidyoutubeplayer:core:12.1.0`)
  - Volley (`com.android.volley:volley:1.2.1`)

## Project Structure

```
app/src/main/
├── java/com/example/greencycle/
│   ├── MainActivity.java               # Home screen
│   ├── what_happens_to_my_waste.java   # Plastic waste video
│   ├── waste_guide.java                # Waste guide menu
│   ├── LearnMoreGeneral.java           # General waste info
│   ├── LearnMoreRecycling.java         # Recycling info
│   ├── LearnMoreCompostable.java       # Composting info
│   ├── reciclyng_locations.java        # WebView – recycling locations
│   ├── reduce_your_waste.java          # Waste reduction menu + video
│   ├── Reduce_Plastic_Usage.java       # Plastic reduction tips
│   ├── CompostingAtHome.java           # Composting at home tips
│   └── calculator.java                 # CO₂ footprint calculator
├── res/
│   ├── layout/                         # XML layouts for each activity
│   ├── drawable/                       # Images and icons
│   ├── raw/                            # Local MP4 video files
│   └── menu/bottom_menu.xml            # Bottom navigation menu
└── AndroidManifest.xml
```

## CO₂ Calculator Methodology

The calculator uses the following emission factors (approximate):

| Source | Factor |
|--------|--------|
| Car | 0.192 kg CO₂ / km |
| Electricity | 0.233 kg CO₂ / kWh |
| Flights | 250 kg CO₂ / flight (annualised monthly) |

Results are presented in **kg CO₂ per month** along with personalised tips identifying the user's biggest emission source.

## Getting Started

1. Clone the repository
2. Open the project in **Android Studio**
3. Sync Gradle dependencies
4. Run on an emulator or physical device (Android 7.0+)

> An internet connection is required for the Recycling Locations screen (loads mywaste.ie).

## Permissions

| Permission | Reason |
|------------|--------|
| `INTERNET` | Required to load the MyWaste.ie recycling locations page |

## Known Issues

No known issues.

## License

This project was created for educational purposes.
>>>>>>> 464a6bd (Upload inicial do projeto GreenCycle: meu primeiro app de curso)
