# Planejador de Viagens

Estimate travel fuel cost with a three-step distance, efficiency and price calculator.

## Run locally

Open this directory in Android Studio with JDK 17, Gradle 8.11.1 and Android SDK 35. Sync the project and run the app module on API 26 or later.

The estimate covers fuel only.

## Project structure

The Android activity owns the screen and events. Trip lives in the domain package and isolates business behavior.

## Verification

Compile the app module with SDK 35 and exercise the screen on a device or emulator.

<!-- fluxo -->
## Fluxo da aplicação

Informe a distância, o consumo e o preço por litro. Para 360 km a 12 km/L, o aplicativo estima 30 litros e um custo de R$ 180,00 a R$ 6,00 por litro.

_Capturas da Activity com Robolectric em modo gráfico nativo, API 34._

| Início da viagem | Distância informada | Consumo e custo estimados |
| --- | --- | --- |
| <img src="docs/fluxo/1.png" width="310" alt="Início da viagem"> | <img src="docs/fluxo/2.png" width="310" alt="Distância informada"> | <img src="docs/fluxo/3.png" width="310" alt="Consumo e custo estimados"> |
<!-- /fluxo -->
