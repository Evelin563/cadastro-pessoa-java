# Cadastro de pessoa em Java

Programa de console que dá boas-vindas, solicita seis informações e exibe um resumo do cadastro. Os dados ficam apenas na memória durante a execução.

## Como executar

Com o JDK instalado, abra o terminal na pasta do projeto e execute os comandos abaixo.

```sh
javac -encoding UTF-8 CadastroPessoa.java
java CadastroPessoa
```

Digite um dado por linha e pressione Enter após cada resposta. Informe o peso em quilogramas e a altura em metros. Os dois campos aceitam vírgula ou ponto decimal.

## Exemplo de execução com dados fictícios

```text
Boas-vindas ao cadastro de pessoas!
Nome completo: Ana Júlia da Silva
CPF: 000.000.000-00
Idade em anos: 28
Peso em kg (ex. 68,5): 62,5
Altura em metros (ex. 1,75): 1.68
Estado civil: União estável

Dados do cadastro
Nome completo: Ana Júlia da Silva
CPF: 000.000.000-00
Idade: 28 anos
Peso: 62,50 kg
Altura: 1,68 m
Estado civil: União estável
```

## Tipos de dados

- `String` preserva espaços no nome e no estado civil, além dos zeros iniciais e da pontuação do CPF.
- `int` representa a idade em anos completos.
- `double` representa o peso e a altura, exibidos com duas casas decimais.

O programa usa `Scanner.nextLine()` para ler cada linha inteira e converte os campos numéricos após a leitura. O exercício pressupõe entradas válidas.
