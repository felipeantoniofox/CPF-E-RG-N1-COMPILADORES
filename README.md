<div align="center">

# 🪪 Validador de CPF e RG

**Programa de linha de comando em Java que valida CPF e RG em etapas (estados)**

Trabalho N1 — Compiladores

![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Terminal](https://img.shields.io/badge/Interface-Terminal-4D4D4D?style=for-the-badge&logo=windowsterminal&logoColor=white)
![Dependências](https://img.shields.io/badge/Depend%C3%AAncias-nenhuma-2EA44F?style=for-the-badge)

</div>

---

## 📑 Sumário

- [Sobre](#-sobre)
- [Funcionalidades](#-funcionalidades)
- [Como executar](#-como-executar)
- [Exemplo de uso](#-exemplo-de-uso)
- [Como funciona](#-como-funciona)
- [Casos de teste](#-casos-de-teste)
- [Limitações conhecidas](#-limitações-conhecidas)
- [Estrutura do projeto](#-estrutura-do-projeto)

## 📖 Sobre

O programa lê um documento digitado pelo usuário, descarta tudo o que não for número e verifica se ele é válido. No CPF, os dois dígitos verificadores são recalculados e comparados com os informados. No RG, é conferida apenas a quantidade de dígitos.

## ✨ Funcionalidades

- ✅ Validação de **CPF** pelos dois dígitos verificadores
- ✅ Validação de **RG** pela quantidade de dígitos (9 ou 10)
- ✅ Aceita entrada com ou sem pontuação (`529.982.247-25` ou `52998224725`)
- ✅ Menu interativo que se repete até o usuário escolher sair

## 🚀 Como executar

**Pré-requisito:** [JDK](https://adoptium.net/) 17 ou superior (testado com o JDK 21).

```bash
# 1. Clone o repositório
git clone https://github.com/felipeantoniofox/CPF-E-RG-N1-COMPILADORES.git
cd CPF-E-RG-N1-COMPILADORES

# 2. Compile
javac -encoding utf-8 -d out src/ValidadorDocumento.java

# 3. Execute
java -cp out ValidadorDocumento
```

> 💡 Se os acentos aparecerem errados no terminal do Windows, rode `chcp 65001` e execute com `java -Dstdout.encoding=UTF-8 -cp out ValidadorDocumento`.

## 💻 Exemplo de uso

```text
Escolha uma opção:
1 - Validar CPF
2 - Validar RG
3 - Sair
Digite sua opção: 1
Digite o CPF para validação: 529.982.247-25
CPF válido!

Escolha uma opção:
1 - Validar CPF
2 - Validar RG
3 - Sair
Digite sua opção: 3
Saindo do programa...
```

## ⚙️ Como funciona

### Validação do CPF

```mermaid
flowchart TD
    A([Entrada]) --> B[Remove caracteres não numéricos]
    B --> C{Tem 11 dígitos?}
    C -- Não --> X([❌ CPF inválido])
    C -- Sim --> D[Estado 2: calcula o 1º dígito verificador]
    D --> E[Estado 3: calcula o 2º dígito verificador]
    E --> F{Estado 4: os dois dígitos conferem?}
    F -- Não --> X
    F -- Sim --> V([✅ CPF válido])
```

| Dígito | Base do cálculo | Pesos |
|:------:|-----------------|-------|
| 1º | 9 primeiros dígitos | 10 → 2 |
| 2º | 9 primeiros dígitos + 1º dígito calculado | 11 → 2 |

Em ambos os casos, soma-se cada dígito multiplicado pelo seu peso e calcula-se `resto = soma % 11`. Se o resto for menor que 2, o dígito é `0`; caso contrário, é `11 - resto`.

### Validação do RG

O RG é considerado válido quando, depois de removidos os caracteres não numéricos, sobram **9 ou 10 dígitos**.

## 🧪 Casos de teste

Resultados obtidos executando o programa:

| Documento | Entrada | Resultado | Motivo |
|:---------:|---------|:---------:|--------|
| CPF | `529.982.247-25` | ✅ Válido | Dígitos verificadores corretos |
| CPF | `52998224725` | ✅ Válido | Mesmo CPF, sem pontuação |
| CPF | `123.456.789-00` | ❌ Inválido | Dígitos verificadores incorretos |
| CPF | `123` | ❌ Inválido | Menos de 11 dígitos |
| RG | `12.345.678-9` | ✅ Válido | 9 dígitos |
| RG | `1234567890` | ✅ Válido | 10 dígitos |
| RG | `1234` | ❌ Inválido | Menos de 9 dígitos |

## ⚠️ Limitações conhecidas

| Situação | Comportamento atual |
|----------|---------------------|
| CPF com todos os dígitos iguais (`111.111.111-11`) | É aceito como válido, pois a conta dos verificadores fecha |
| Letras misturadas ao documento (`abc529.982.247-25`) | São ignoradas, e o documento é avaliado só pelos números |
| RG terminado em `X` (`12.345.678-X`) | O `X` é descartado, e o RG é recusado por ficar com 8 dígitos |
| Dígito verificador do RG | Não é calculado |
| Letra digitada no menu | O programa encerra com `InputMismatchException` |

> A validação confere apenas o **formato e o cálculo** do documento. Ela não consulta nenhum órgão oficial nem garante que o documento exista.

## 📂 Estrutura do projeto

```text
CPF-E-RG-N1-COMPILADORES/
├── src/
│   └── ValidadorDocumento.java   # Código-fonte
├── .gitignore
└── README.md
```

---

<div align="center">

Publicado por [@felipeantoniofox](https://github.com/felipeantoniofox)

</div>
