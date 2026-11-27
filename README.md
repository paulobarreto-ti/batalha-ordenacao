# Batalha dos Algoritmos de Ordenação

Projeto Final da disciplina **Projeto e Análise de Algoritmos** (Prof. Alexandre Barbosa de Souza).  
O objetivo deste projeto é implementar, analisar e comparar o desempenho empírico de diferentes algoritmos de ordenação clássicos em Java, relacionando os resultados obtidos com a análise assintótica teórica.

## Algoritmos Implementados

| Paradigma | Algoritmo | Complexidade (Pior Caso) | Complexidade (Melhor Caso) | Espaço Auxiliar |
| :--- | :--- | :---: | :---: | :---: |
| Força Bruta | **Bubble Sort** | $O(n^2)$ | $\Omega(n)$ | $O(1)$ |
| Força Bruta | **Insertion Sort** | $O(n^2)$ | $\Omega(n)$ | $O(1)$ |
| Força Bruta | **Selection Sort** | $O(n^2)$ | $\Omega(n^2)$ | $O(1)$ |
| Divisão e Conquista | **Merge Sort** | $O(n \log n)$ | $\Omega(n \log n)$ | $O(n)$ |
| Divisão e Conquista | **Quick Sort** | $O(n^2)$ | $\Omega(n \log n)$ | $O(\log n)$ |

## Estrutura do Projeto

- `SortingAlgorithm.java`: Interface padrão com assinaturas para ordenação, validação e coleta de métricas.
- `BubbleSort.java`, `InsertionSort.java`, `SelectionSort.java`: Implementações dos algoritmos quadráticos.
- `MergeSort.java`, `QuickSort.java`: Implementações dos algoritmos baseados em divisão e conquista.
- `Main.java`: Classe principal que gera os conjuntos de dados, executa os benchmarks (5 execuções descartando a primeira de *warm-up*) e exporta os resultados.
- `resultados.csv`: Arquivo gerado contendo a média de tempo (ns e ms), comparações e trocas/movimentações para cada cenário.

## Como Compilar e Executar

### Pré-requisitos
- Java Development Kit (**JDK 11** ou superior) instalado e configurado no `PATH`.

### Passos no Terminal
1. Clone ou baixe este repositório e acesse a pasta do projeto:
   ```bash
   cd batalha-ordenacao
   ```
2. Compile todos os arquivos `.java`:
   ```bash
   javac *.java
   ```
3. Execute a classe principal:
   ```bash
   java Main
   ```
4. Ao final da execução, os resultados experimentais atualizados serão salvos automaticamente no arquivo `resultados.csv`.
