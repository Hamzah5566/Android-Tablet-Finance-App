# Tablet Finance Calculator

An Android app that works out what a tablet costs when bought on credit: the monthly instalment
and the total credit price once interest is applied.

## What it does

Choose one of three tablets, enter your name and a message, and the app returns the monthly
instalment and the total amount payable over a 24-month term.

| Option | Price |
|---|---|
| Small | R2 500 |
| Medium | R3 500 |
| Large | R4 500 |

Interest and the term are held as named constants rather than scattered through the
calculation, so the finance terms are defined in one place.

## What it demonstrates

- Named constants for business rules instead of magic numbers in the logic
- Branching on user input to select a price
- Financial arithmetic applying an interest rate across a fixed term
- Android activity lifecycle and event handling
- XML layout design separated from the Java logic

## Running it

Clone the repository and open it in Android Studio, then run the `app` configuration on an
emulator or a device.

```bash
git clone https://github.com/Hamzah5566/Android-Tablet-Finance-App.git
```

Requires JDK 17, which the Android Gradle Plugin needs.

## Built with

Java, the Android SDK, and Gradle with the Kotlin DSL.
