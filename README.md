# HSBC Bank APP — Android Coding Assessment

A retail banking Android application built with Kotlin, Jetpack Compose, Clean Architecture and MVVM.

## Features
- AndroidX SplashScreen API launch experience followed by an in-app branded transition to mock login.
- Mock credentials: `testuser` / `Password123`.
- Customer name, username and email loaded from `GET https://jsonplaceholder.typicode.com/users` (first user is used).
- Three locally mocked accounts with the exact assessment balances:
  - Current Account — **** 1234 — £5,250.00
  - Savings Account — **** 5678 — £12,750.00
  - Credit Card — **** 9012 — £1,200.00
- Bottom navigation: Home, Payments, Cards and Profile.
- Loading, retry and API error states.
- Logout clears the in-memory mock session.
- System light/dark theme.
- Unit tests for login validation and customer repository success/failure.

## Architecture
The app is separated into layers:

- **domain**: models, repository contracts and use cases. No Android or networking dependencies.
- **data**: Retrofit API, DTO-to-domain mapper and repository implementations.
- **presentation**: Compose screens, navigation, ViewModels and immutable UI state.
- **di**: Hilt modules for Retrofit and repository bindings.

The UI observes `StateFlow` from ViewModels. The Home and Profile tabs share one customer ViewModel so tab changes do not trigger duplicate customer requests. ViewModels invoke use cases; use cases depend on domain repository interfaces. Data implementations fulfil those contracts.

## Libraries and decisions
- Kotlin + Jetpack Compose + Material 3 for declarative UI.
- MVVM with `StateFlow` for lifecycle-aware state.
- Clean Architecture to keep business rules independent from UI and data sources.
- Retrofit + Gson for the JSONPlaceholder REST API.
- Kotlin Coroutines for suspend network calls.
- Hilt for dependency injection.
- Navigation Compose for tab and app navigation.
- JUnit + MockK + kotlinx-coroutines-test dependencies for unit testing.

## Build and run
1. Open the `RetailBanking` folder in Android Studio (a recent version with JDK 17 support).
2. Allow Gradle sync to download dependencies.
3. Run the `app` configuration on an emulator or Android device (API 26+).
4. Ensure the device has internet access for customer information.

## Known limitations
- Authentication is intentionally mock-only; credentials are hardcoded for this assessment.
- The session is held in memory and does not survive process death.
- Account details and balances are local mock data, not retrieved from a bank.
- Payments and Cards are placeholder screens.
- JSONPlaceholder is a public demo API; availability and returned data are outside this app's control.
- No real banking credentials should be entered.