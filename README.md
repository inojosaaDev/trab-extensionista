# Calculadora de Combustível

App Android em Kotlin que calcula quanto você vai gastar de combustível em uma viagem.

## Como funciona
1. Informe o **preço do litro** do combustível.
2. Informe o **consumo do veículo** (km/l).
3. Informe a **distância da viagem** (km).
4. O app mostra o **custo total** e um resumo dos dados.

Cálculo: `custo = (distância / consumo) × preço por litro`

## Tecnologias
- Kotlin
- Android Views (XML) + Material Components
- Gradle (Kotlin DSL)

## Como rodar
1. Abra a pasta no Android Studio.
2. Aguarde o sync do Gradle.
3. Execute em um emulador ou dispositivo (minSdk 24).

## Estrutura
- `MainActivity` – tela inicial
- `PrecoCombustivelActivity` → `ConsumoLitroActivity` → `DistanciaActivity` → `ResultadoActivity` – fluxo do cálculo
