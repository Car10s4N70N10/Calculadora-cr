# Calculadora C.R — C.R Software

Calculadora simples para Android, tela vertical, com botões grandes e
legíveis para usar no sol. Visual claro com laranja forte, igual ao
Comanda Prazo.

## O que ela faz

- Dígitos 0–9, ponto decimal, soma (+), subtração (−), multiplicação (×)
  e divisão (÷), porcentagem (%), trocar sinal (+/-), apagar o último
  dígito (⌫), limpar tudo (C) e igual (=).
- A conta é resolvida na sequência digitada: ao apertar um operador, a
  conta anterior já é resolvida na hora. Ex.: 2 + 3 × 4 = 20
  (primeiro 2+3=5, depois 5×4=20).
- Porcentagem: 200 + 10% = 220 (10% de 200). Sem operador, 50% = 0,5.
- Divisão por zero não trava o app: mostra
  "Não dá para dividir por zero".
- O visor mostra a conta digitada em cima e o resultado grande embaixo.
- Rodapé com a marca C.R Software, e-mail clicável
  (unbrellagames@gmail.com) e link do site
  (https://crsoftwarenews.pages.dev).
- v1.1: banner CR Ads oficial embaixo do teclado, em faixa própria
  (sem cobrir botões nem visor), com selo "PUBLICIDADE · CR ADS" e
  rotação a cada ~6 segundos. Busca os anúncios ativos em
  https://crsoftwarenews.pages.dev/sincronizacao.json (chave do
  parceiro `calculadora-cr`); tocar abre o link do anúncio. Sem
  internet ou sem anúncio, o banner some sem deixar buraco e a
  calculadora funciona normal. Trocar a propaganda é no painel do
  site, sem atualizar o app.

## Como abrir

1. Android Studio > **File > Open** > escolha a pasta `calculadora-cr`.
2. Espere o **Gradle Sync** terminar (na primeira vez ele baixa o
   Gradle 8.7 sozinho).
3. Conecte o celular (Depuração USB ligada) ou use um emulador e
   aperte **Run**.

Versões usadas: Android Gradle Plugin 8.5.2, Gradle 8.7, Kotlin 1.9.24,
compileSdk 34, minSdk 26, JDK 17.

## Estrutura do código

- `MainActivity.kt` : tela, botões e visor (só liga os botões).
- `Calculator.kt`   : toda a lógica das contas (sem nada de Android,
  dá para testar no computador).
- `CrAds.kt`        : banner CR Ads oficial (não redesenhar a lógica;
  só package e `CHAVE_PARCEIRO` mudam por aplicativo).

## Compilação sem Gradle

Nesta VM o Gradle não funciona (o daemon não consegue falar pelo
socket loopback). O script `build-manual.sh` compila com aapt2 +
kotlinc + d8 + zipalign + apksigner e assina com a keystore do
projeto. No Android Studio do PC o `./gradlew assembleRelease`
normal funciona.

## Assinatura

A chave fica em `keystore/calculadora-cr.keystore` (cópia em
`~/workspace/tools/signing/`). **Nunca subir a keystore para o
GitHub** — o `.gitignore` já exclui `keystore/`, `*.keystore`,
`build/` e `.gradle/`.
