# SortLab — Laboratório de Ordenação

> Três algoritmos. Uma lista. Diferentes custos computacionais.

O **SortLab** é uma aplicação de console desenvolvida em Java para implementar, executar e comparar algoritmos clássicos de ordenação. O projeto explora não apenas o resultado da ordenação, mas também o custo computacional de cada abordagem por meio da contagem de comparações e movimentações/trocas.

## ✨ Funcionalidades

- Entrada de valores pelo terminal.
- Exibição do vetor original.
- Execução independente de Bubble Sort, Insertion Sort e QuickSort.
- Exibição dos vetores ordenados.
- Contagem de comparações e operações de movimentação/troca.
- Medição ilustrativa do tempo de execução com `System.nanoTime()`.
- Testes automatizados com JUnit 5.

## 🧠 Algoritmos e complexidade

As complexidades abaixo representam a análise assintótica do tempo de execução, não os tempos medidos em uma execução específica.

| Algoritmo | Melhor caso | Caso médio | Pior caso |
|---|---:|---:|---:|
| Bubble Sort* | Θ(n) | Θ(n²) | Θ(n²) |
| Insertion Sort | Θ(n) | Θ(n²) | Θ(n²) |
| QuickSort** | Θ(n log n) | Θ(n log n) | Θ(n²) |

- **Bubble Sort:** esta implementação utiliza interrupção antecipada quando nenhuma troca ocorre durante uma passagem. Por isso, um vetor já ordenado é processado em Θ(n).
- **QuickSort:** a implementação escolhe o último elemento do intervalo como pivô. Essa estratégia pode produzir partições muito desbalanceadas — e custo Θ(n²) — em entradas como vetores já ordenados ou inversamente ordenados.

## 🛠️ Tecnologias

- Java 25
- Maven
- JUnit 5

## ▶️ Como executar

É necessário ter o JDK 25 e o Maven instalados.

Clone o repositório:

```bash
git clone https://github.com/MicheleFranciscaDeAlmeida/SortLab.git
cd SortLab
```

Execute os testes:

```bash
mvn clean test
```

Execute a aplicação:

```bash
mvn exec:java
```

## 🧪 Testes

A suíte de testes contempla, entre outros cenários:

- Ordenação com Bubble Sort.
- Números negativos e valores duplicados com Insertion Sort.
- Vetor vazio com QuickSort.
- Preservação do vetor original.
- Tratamento de algoritmo desconhecido.

**Validação registrada no desenvolvimento:** 5 testes executados, 0 falhas, 0 erros e build concluído com sucesso.

## 📌 Observação sobre desempenho

Os tempos exibidos pelo programa são medições de uma execução e podem variar conforme ambiente, JVM, aquecimento (JIT), tamanho e distribuição dos dados. Para uma comparação de desempenho confiável, seria necessário um protocolo de benchmark controlado, com múltiplas iterações e conjuntos de entrada maiores. As contagens de operações ajudam a observar o comportamento dos algoritmos, mas também dependem da implementação e da entrada utilizada.

## 🎯 Objetivo acadêmico

Projeto desenvolvido para praticar estruturas de dados, algoritmos de ordenação, análise assintótica, implementação em Java e testes automatizados.

---

**SortLab** — Não basta fazer funcionar. É preciso entender o custo computacional da solução.

## 📊 Métricas de operações

A contagem de operações considera as particularidades de cada implementação:

- **Bubble Sort:** contabiliza trocas entre elementos.
- **Insertion Sort:** contabiliza deslocamentos de elementos durante a inserção.
- **QuickSort:** contabiliza trocas realizadas durante o particionamento.

Portanto, embora essas métricas ajudem a observar o comportamento dos algoritmos, elas não representam exatamente a mesma operação em todos os casos.
