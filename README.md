# Supercalculadora DVA

Calculadora científica, financeira e estatística com modo RPN e convencional, pilha visível, memórias M1 a M10 e editor de equações. Inspirada na HP 12C e na HP 48G.

- **Android (APK):** retrato no celular, paisagem no tablet. A tela fica entre a barra de status e a barra dos 3 botões. Não usa internet.
- **Computador:** o arquivo `Supercalculadora_DVA-vX.html` abre no Chrome ou no Edge (paisagem, aceita o teclado físico).

DVABRAO SERVIÇOS LTDA — Daniel Vale Abrão — dvabrao@gmail.com

O APK e o HTML são gerados em **Actions** e publicados em **Releases** quando o envio para `main` tem `[apk]` na mensagem.

## Estrutura
- `app/src/main/assets/index.html` — a calculadora inteira (HTML/CSS/JS, fontes embutidas).
- `app/` — app Android (WebView).
- A versão fica em `app/build.gradle` (`versionName`) e aparece na tela Sobre.
