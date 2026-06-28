# grafosfx

Projeto para a disciplina de Teoria dos Grafos para a disciplina de Engenharia da Computação em 2017 que acha uma solução para um labirinto utilizando o algoritmo de Dijkstra.

Interface em JavaFX: o grafo é carregado de `vertices.txt` e `edges.txt` (dentro das pastas `generic` ou `maze`),
você seleciona uma partida e um destino e a aplicação calcula o caminho.

## Pré-requisitos

- Java 21 (JDK)
- Maven (`mvn`)

## Build

O build gera um jar executável em `dist/grafosfx.jar`.

```sh
# Windows (PowerShell)
./build.ps1

# Linux / macOS
./build.sh
```

Equivalente direto: `mvn clean package`.

## Rodar

Copie todos os arquivos da pasta `generic` ou `maze` para a pasta `dist` e então execute na raiz do projeto:

```sh
java -jar dist/grafosfx.jar
```
