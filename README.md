# ⛽ Calculadora de Combustível

App Android em Kotlin que estima quanto você vai gastar de combustível em uma viagem, para ajudar no planejamento do orçamento.

## Sobre o projeto
A primeira versão foi desenvolvida no 10D Challenge da Escola Nova Era Tech, com auxílio do professor Roque. Depois, o app foi revisado para a **Atividade Extensionista II** do curso de Análise e Desenvolvimento de Sistemas da UNINTER, com aplicação voltada a pessoas do bairro, familiares e amigos.

O projeto se relaciona aos Objetivos de Desenvolvimento Sustentável:
- **ODS 11:** Cidades e Comunidades Sustentáveis
- **ODS 12:** Consumo e Produção Responsáveis

## Como funciona
1. Informe o **preço do litro** do combustível.
2. Informe o **consumo do veículo** (km/l).
3. Informe a **distância da viagem** (km). Para ida e volta, use a distância total.
4. Veja o **custo estimado** e o resumo dos dados.

```
custo = (distância ÷ consumo) × preço do litro
```

Exemplo: 100 km, a 12 km/l, com o litro a R$ 6,00, custa **R$ 50,00**.

> O valor é uma estimativa. O consumo real varia com o trânsito, a estrada, a carga e a forma de dirigir, e o cálculo não inclui pedágios.

## Tecnologias
- Kotlin
- Android Views (XML) e Material Components
- Gradle (Kotlin DSL)

## Como rodar
1. Clone o repositório:
   ```bash
   git clone https://github.com/inojosaaDev/trab-extensionista.git
   ```
2. Abra a pasta no Android Studio e aguarde o sync do Gradle.
3. Execute em um emulador ou celular com Android 7.0 (API 24) ou superior.

## Estrutura
- `MainActivity`: tela inicial
- `PrecoCombustivelActivity` → `ConsumoLitroActivity` → `DistanciaActivity` → `ResultadoActivity`: fluxo do cálculo

## Melhorias futuras
- Facilitar a obtenção dos dados pedidos pelo app, como o consumo do veículo.
- Estudar uma função para motoristas de aplicativo, considerando distância percorrida e lucros.

## Autores
- Matheus Inojosa Gomes
- Lucas Pereira Silva
