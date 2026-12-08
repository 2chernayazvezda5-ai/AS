# Projeto Calculadora – FinançApp

**Autor:** Matheus R. Teixeira
**Repositório:** [https://github.com/2chernayazvezda5-ai/AS](https://github.com/2chernayazvezda5-ai/AS)

## Descrição do projeto

Módulo de cálculos matemáticos básicos desenvolvido em Java para a startup fictícia **FinançApp**, aplicativo de controle de finanças pessoais. O módulo será usado em funcionalidades como orçamento mensal, divisão de despesas e projeção de economia. O projeto aplica práticas de qualidade de software: testes unitários, tratamento de erros, refatoração, documentação JavaDoc e versionamento com Git.

## Objetivo da atividade

Desenvolver a capacidade prática de construir, validar, manter e documentar software, aplicando testes funcionais e unitários, tratamento de erros, refatoração, documentação técnica e versionamento.

## Tecnologias utilizadas

- Java 17 (JDK)
- Maven (gerenciamento do projeto e execução dos testes)
- JUnit 5 (testes unitários)
- JavaDoc (documentação técnica em HTML)
- Git e GitHub (versionamento)
- Arch Linux (ambiente de desenvolvimento)

## Estrutura do projeto

```
projeto_calculadora/
├── pom.xml
├── docs/                      # JavaDoc gerado (abra docs/index.html)
├── prints/                    # evidências (prints)
└── src/
    ├── main/java/calculadora/Calculadora.java
    └── test/java/calculadora/TesteCalculadora.java
```

## Explicação das operações

A classe `Calculadora` possui o método `calc(int a, int b, String operador)`, que retorna o resultado como texto.

| Operador | Operação | Exemplo | Resultado |
|----------|----------|---------|-----------|
| `+` | Soma | `calc(5, 3, "+")` | `8` |
| `-` | Subtração | `calc(10, 4, "-")` | `6` |
| `*` | Multiplicação | `calc(6, 7, "*")` | `42` |
| `/` | Divisão (resultado decimal) | `calc(10, 4, "/")` | `2.5` |
| `/` com divisor 0 | Divisão por zero | `calc(10, 0, "/")` | `Erro: divisão por zero` |
| outro | Operação inválida | `calc(10, 5, "%")` | `Erro: operação inválida` |

**Tratamento de erros:** o método nunca lança exceção. Divisão por zero, operador inválido e operador nulo retornam uma mensagem, evitando que o programa seja interrompido.

## Testes unitários

A classe `TesteCalculadora` (JUnit 5) contém 6 testes: soma, subtração, multiplicação, divisão, divisão por zero e operação inválida. Cada teste imprime a **entrada utilizada**, o **resultado esperado** e o **resultado obtido**.

Para executar: `mvn test`

![Execução dos testes](prints/testes.png)

## Refatoração

Feita na branch `Refatoracao`. Técnicas aplicadas:

- Extração de métodos (`somar`, `subtrair`, `multiplicar`, `dividir`);
- Substituição da cadeia de `if/else` por `switch`;
- Constantes para as mensagens de erro (sem textos repetidos);
- Nomes de variáveis mais claros (`op` → `operador`, `a/b` → `dividendo/divisor` na divisão).

Os 6 testes foram executados novamente após a refatoração e continuaram passando.

![Testes após refatoração](prints/testes-refatoracao.png)

## Documentação JavaDoc

O código possui comentários técnicos e JavaDoc (`@author`, `@version`, `@param`, `@return`). A documentação HTML foi gerada na pasta `docs/`:

```
javadoc -private -encoding UTF-8 -docencoding UTF-8 -charset UTF-8 -d docs -sourcepath src/main/java calculadora
```

![JavaDoc - página inicial](prints/javadoc-index.png)

![JavaDoc - classe Calculadora](prints/javadoc-classe.png)

## Branches

- `main`: branch principal, com o projeto final integrado;
- `Refatoracao`: branch onde o código foi refatorado e documentado.

## Link do repositório

https://github.com/2chernayazvezda5-ai/AS
