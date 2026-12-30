# SortLab — Laboratório de Ordenação

> **Três algoritmos. Uma lista. Diferentes custos computacionais.**

O **SortLab** é uma aplicação de console desenvolvida em Java para implementar, executar e comparar algoritmos clássicos de ordenação.

O projeto explora não apenas o resultado da ordenação, mas também o custo computacional de cada abordagem, considerando comparações, trocas, deslocamentos e tempo de execução.

## ✨ Funcionalidades

- Entrada de valores pelo terminal.
- Exibição do vetor original.
- Execução independente de Bubble Sort, Insertion Sort e QuickSort.
- Exibição dos vetores ordenados.
- Contagem de comparações e operações de movimentação ou troca.
- Medição ilustrativa do tempo de execução com `System.nanoTime()`.
- Testes automatizados com JUnit 5.

## 🧠 Algoritmos e complexidade

As complexidades abaixo representam a análise assintótica do tempo de execução, não os tempos medidos em uma execução específica.

| Algoritmo | Melhor caso | Caso médio | Pior caso |
|---|---:|---:|---:|
| Bubble Sort* | Θ(n) | Θ(n²) | Θ(n²) |
| Insertion Sort | Θ(n) | Θ(n²) | Θ(n²) |
| QuickSort** | Θ(n log n) | Θ(n log n) | Θ(n²) |

**Bubble Sort:** utiliza interrupção antecipada quando nenhuma troca ocorre durante uma passagem. Por isso, um vetor já ordenado pode ser processado em Θ(n).

**Insertion Sort:** apresenta melhor desempenho quando os elementos já estão ordenados, pois não precisa realizar deslocamentos significativos.

**QuickSort:** utiliza o último elemento do intervalo como pivô. Essa estratégia pode produzir partições muito desbalanceadas, resultando em Θ(n²), especialmente em entradas já ordenadas ou inversamente ordenadas.

## 📊 Métricas de operações

O SortLab também contabiliza operações realizadas durante a execução dos algoritmos.

Cada implementação possui particularidades:

- **Bubble Sort:** contabiliza trocas entre elementos.
- **Insertion Sort:** contabiliza deslocamentos de elementos durante a inserção.
- **QuickSort:** contabiliza trocas realizadas durante o particionamento.

Essas métricas permitem observar o comportamento dos algoritmos, mas não representam exatamente a mesma operação em todos os casos.

## 🛠️ Tecnologias

- **Java 25** — implementação dos algoritmos.
- **Maven** — gerenciamento e execução do projeto.
- **JUnit 5** — testes automatizados.

## ▶️ Como executar

É necessário ter o JDK 25 e o Maven instalados.

### 1. Clone o repositório

```bash
git clone https://github.com/MicheleFranciscaDeAlmeida/SortLab.git
cd SortLab
```

### 2. Execute os testes

```bash
mvn clean test
```

### 3. Execute a aplicação

```bash
mvn exec:java
```

## 🧪 Testes automatizados

A suíte de testes contempla diferentes cenários:

- Ordenação com Bubble Sort.
- Números negativos e valores duplicados com Insertion Sort.
- Vetor vazio com QuickSort.
- Preservação do vetor original.
- Tratamento de algoritmo desconhecido.

**Validação registrada no desenvolvimento:**

| Resultado | Quantidade |
|---|---:|
| Testes executados | 5 |
| Falhas | 0 |
| Erros | 0 |
| Testes ignorados | 0 |

**Build:** SUCCESS ✅

## 📌 Observações sobre desempenho

Os tempos exibidos pelo programa correspondem a medições de uma execução e podem variar conforme o ambiente, a JVM, o aquecimento do JIT, o tamanho e a distribuição dos dados.

Uma comparação de desempenho confiável exigiria um protocolo de benchmark controlado, com múltiplas iterações e conjuntos de entrada maiores.

As contagens de operações ajudam a observar o comportamento dos algoritmos, mas também dependem da implementação e da entrada utilizada.

## 📱 SortLab em imagens

Uma apresentação visual do projeto, mostrando sua proposta, implementação, comparação entre algoritmos e análise de complexidade.

<p align="center">
  <a href="docs/images/stories/hook.png">
    <img src="docs/images/stories/hook.png" width="180" alt="Story 1 — Apresentação do SortLab">
  </a>
  <a href="docs/images/stories/codigo.png">
    <img src="docs/images/stories/codigo.png" width="180" alt="Story 2 — Código e implementação">
  </a>
  <a href="docs/images/stories/tres-algoritmos.png">
    <img src="docs/images/stories/tres-algoritmos.png" width="180" alt="Story 3 — Comparação dos três algoritmos">
  </a>
</p>

<p align="center">
  <a href="docs/images/stories/complexidade.png">
    <img src="docs/images/stories/complexidade.png" width="180" alt="Story 4 — Análise de complexidade">
  </a>
  <a href="docs/images/stories/resultado.png">
    <img src="docs/images/stories/resultado.png" width="180" alt="Story 5 — Resultados e testes">
  </a>
</p>

## 🎯 Objetivo acadêmico

Projeto desenvolvido para praticar:

- Algoritmos de ordenação.
- Análise assintótica.
- Implementação em Java.
- Contagem de operações.
- Testes automatizados.
- Análise do custo computacional.

---

**SortLab** — Não basta fazer funcionar. É preciso entender o custo computacional da solução.