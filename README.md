# BVG Departures

[![CI](https://github.com/MarceloFreitasx/BVGDepartures/actions/workflows/ci.yml/badge.svg)](https://github.com/MarceloFreitasx/BVGDepartures/actions/workflows/ci.yml)

A native Android app for Berlin public transport: real-time departures, favourite stops and stops near you. Built with Kotlin and Jetpack Compose as a showcase of modern Android development.

> **Work in progress.** The design system and the departure list components are done; the data layer and the screens are next. See the [roadmap](#roadmap).

## Features (planned)

- Real-time departures for a stop, grouped by product (S-Bahn, U-Bahn, Tram, Bus), with delays and cancellations
- Stop search and favourite stops
- Stops near you, with a well-handled location permission flow
- Offline mode: the last saved departures, shown with their planned times
- "Your train leaves in X min" reminder
- Home screen widget for a favourite stop

## Tech stack

| Area | Choice |
|---|---|
| Language | Kotlin |
| UI | Jetpack Compose, Material 3 |
| Architecture | MVVM with unidirectional data flow, multi-module |
| Async | Coroutines and Flow |
| Dependency injection | Hilt (KSP) |
| Network | Retrofit, OkHttp, kotlinx.serialization |
| Local storage | Room |
| Testing | JUnit, kotlinx-coroutines-test, Turbine |
| Build | Gradle Kotlin DSL, version catalog, convention plugins |
| CI | GitHub Actions: lint, unit tests and a debug build on every push |

## Architecture

The app follows the [official Android architecture guidance](https://developer.android.com/topic/architecture): the UI observes state from a ViewModel, the ViewModel talks to repositories, and repositories combine the network and the local database.

```
app/                   MainActivity, navigation, root DI
core/designsystem/     theme (colors, type, spacing) and shared Compose components
core/network/          Retrofit API and network models (…Dto)
core/database/         Room database and entities (…Entity)
core/data/             repositories, domain models, mappers
feature/departures/    real-time departures of a stop
```

Each model has one name per layer, so the layer is clear from the name alone: `DepartureDto` (API) → `Departure` (domain) → `DepartureUi` (screen).

Shared build setup lives in convention plugins under [`build-logic/`](build-logic), so every module declares only what is specific to it.

### Design system

[`core/designsystem`](core/designsystem) holds the tokens and the reusable components:

- **Tokens:** light and dark color schemes, extra colors (`MaterialTheme.extendedColors`), line colors, the Inter type scale with tabular numbers for times, and a spacing scale
- **Components:** `LineBadge`, `StatusChip`, `ProductTag`, `LiveIndicator`, `Countdown` and a `Modifier.shimmer` for loading placeholders

Components size themselves from their content, so they keep working with large font sizes.

## Data

Departure data comes from [v6.bvg.transport.rest](https://v6.bvg.transport.rest), a free public API for Berlin and Brandenburg transit data. It needs no API key. The app refreshes only while a screen is open and caches results, to keep within the API's rate limit.

## Build and run

Requirements: the latest stable Android Studio. The project uses compileSdk 37 and minSdk 26.

```bash
git clone https://github.com/MarceloFreitasx/BVGDepartures.git
```

Open the folder in Android Studio and run the `app` configuration. To run the same checks as CI:

```bash
./gradlew lint testDebugUnitTest assembleDebug
```

## Roadmap

- [x] Project setup: modules, Hilt, convention plugins, CI
- [x] Design system: tokens and base components
- [x] Departure list components: row, group, loading placeholder
- [ ] Departures of a stop: network to screen, with loading, empty and error states
- [ ] Stop search and favourites (Room)
- [ ] Offline-first: show the last saved departures without a connection
- [ ] Stops near you (location permission)
- [ ] Reminder notification (WorkManager) and home screen widget (Glance)
- [ ] Screenshot tests and ViewModel tests with fakes
- [ ] Screenshots in this README

## Credits

- Data: [transport.rest](https://transport.rest)
- Font: [Inter](https://rsms.me/inter/), under the SIL Open Font License ([license](core/designsystem/licenses/Inter-OFL.txt))

This is an independent personal project. It is not affiliated with or endorsed by BVG (Berliner Verkehrsbetriebe).
