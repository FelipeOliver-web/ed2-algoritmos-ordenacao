# Algoritmos de Ordenação - Estruturas de Dados 2

**Instituição:** Unipê - Centro Universitário de João Pessoa  
**Professor:** Edkallenn (Ed)  
**Disciplina:** Estruturas de Dados 2  
**Integrantes:** Felipe de Oliveira e Erick Schinneyder  
**Vídeo Explicativo:** LINK_DO_VIDEO_AQUI  

---

## 📌 Sobre o Trabalho
Este projeto implementa, analisa e compara três algoritmos fundamentais de ordenação de dados em Java: **Bubble Sort**, **Selection Sort** e **Merge Sort** (recursivo). O objetivo é demonstrar didaticamente o funcionamento interno de cada algoritmo passo a passo, além de realizar um benchmark empírico comparando o tempo de execução com 50.000 elementos aleatórios para confrontar a prática com a complexidade assintótica teórica (Notação Big-O).

---

## 📊 Tabela de Complexidade

| Algoritmo | Melhor Caso | Caso Médio | Pior Caso | Memória Adicional | Estável? | Estratégia |
| :--- | :---: | :---: | :---: | :---: | :---: | :--- |
| **Bubble Sort** | $O(n)$ | $O(n^2)$ | $O(n^2)$ | $O(1)$ | Sim | Troca de vizinhos adjacentes com flag de parada |
| **Selection Sort** | $O(n^2)$ | $O(n^2)$ | $O(n^2)$ | $O(1)$ | Não | Seleção do menor elemento restante (máx. $n-1$ trocas) |
| **Merge Sort** | $O(n \log n)$ | $O(n \log n)$ | $O(n \log n)$ | $O(n)$ | Sim | Dividir e Conquistar com intercalação auxiliar |

---

## 📂 Estrutura dos Arquivos

```text
ed2-algoritmos-ordenacao/
│
├── BubbleSort.java     # Implementação do Bubble Sort com flag de parada antecipada
├── SelectionSort.java  # Implementação do Selection Sort com redução de trocas
├── MergeSort.java      # Implementação recursiva do Merge Sort (Dividir e Conquistar)
├── Main.java           # Demonstração didática (Parte A) e benchmark comparativo (Parte B)
├── README.md           # Documentação completa do projeto
└── .gitignore          # Ignora binários compilados (*.class)
```

---

## 🚀 Como Compilar e Executar

O projeto foi construído em Java puro (sem dependências externas, Maven ou Gradle), compatível com Java 11 ou superior.

### 1. Compilação
Abra o terminal dentro da pasta `ed2-algoritmos-ordenacao` e execute:
```bash
javac *.java
```

### 2. Execução
Execute a classe principal:
```bash
java Main
```

---

## 🖥️ Exemplo Real da Saída de Execução

Abaixo segue um trecho real da saída gerada pelo programa:

```text
==============================================================================
   UNIPÊ - CENTRO UNIVERSITÁRIO DE JOÃO PESSOA
   Disciplina: Estruturas de Dados 2 | Professor: Edkallenn (Ed)
   Tema: Algoritmos de Ordenação (Bubble Sort, Selection Sort, Merge Sort)
   Integrantes: Felipe de Oliveira e Erick Schinneyder
==============================================================================

##############################################################################
   PARTE A: DEMONSTRAÇÃO DIDÁTICA PASSO A PASSO (Vetor Pequeno)
##############################################################################
Vetor Base Original: [64, 25, 12, 22, 11]

------------------------------------------------------------------------------
>>> 1. BUBBLE SORT (Comparações de vizinhos e flutuação do maior)
------------------------------------------------------------------------------
Antes:  [64, 25, 12, 22, 11]
Passos de execução:
  [Passo 1] Troca: 64 <-> 25 => [25, 64, 12, 22, 11]
  [Passo 1] Troca: 64 <-> 12 => [25, 12, 64, 22, 11]
  [Passo 1] Troca: 64 <-> 22 => [25, 12, 22, 64, 11]
  [Passo 1] Troca: 64 <-> 11 => [25, 12, 22, 11, 64]
  [Passo 2] Troca: 25 <-> 12 => [12, 25, 22, 11, 64]
  [Passo 2] Troca: 25 <-> 22 => [12, 22, 25, 11, 64]
  [Passo 2] Troca: 25 <-> 11 => [12, 22, 11, 25, 64]
  [Passo 3] Troca: 22 <-> 11 => [12, 11, 22, 25, 64]
  [Passo 4] Troca: 12 <-> 11 => [11, 12, 22, 25, 64]
Depois: [11, 12, 22, 25, 64]
Validação: [OK] Vetor ordenado com sucesso!

------------------------------------------------------------------------------
>>> 2. SELECTION SORT (Seleção do menor e troca direta)
------------------------------------------------------------------------------
Antes:  [64, 25, 12, 22, 11]
Passos de execução:
  [Passo 1] Menor encontrado: 11 na pos 4 -> Troca com v[0]=64 => [11, 25, 12, 22, 64]
  [Passo 2] Menor encontrado: 12 na pos 2 -> Troca com v[1]=25 => [11, 12, 25, 22, 64]
  [Passo 3] Menor encontrado: 22 na pos 3 -> Troca com v[2]=25 => [11, 12, 22, 25, 64]
  [Passo 4] Elemento v[3]=25 já é o menor do trecho restante. Nenhuma troca necessária.
Depois: [11, 12, 22, 25, 64]
Validação: [OK] Vetor ordenado com sucesso!

------------------------------------------------------------------------------
>>> 3. MERGE SORT (Dividir e Conquistar: divisões sucessivas e intercalação)
------------------------------------------------------------------------------
Antes:  [64, 25, 12, 22, 11]
Passos de execução:
  [Divisão] Intervalo [0..4] (tam=5) -> quebrado em [0..2] e [3..4]
  [Divisão] Intervalo [0..2] (tam=3) -> quebrado em [0..1] e [2..2]
  [Divisão] Intervalo [0..1] (tam=2) -> quebrado em [0..0] e [1..1]
  [Junção / Merge] Intercalado [0..1]: [25, 64]
  [Junção / Merge] Intercalado [0..2]: [12, 25, 64]
  [Divisão] Intervalo [3..4] (tam=2) -> quebrado em [3..3] e [4..4]
  [Junção / Merge] Intercalado [3..4]: [11, 22]
  [Junção / Merge] Intercalado [0..4]: [11, 12, 22, 25, 64]
Depois: [11, 12, 22, 25, 64]
Validação: [OK] Vetor ordenado com sucesso!

##############################################################################
   PARTE B: BENCHMARK E COMPARATIVO DE TEMPO (50.000 Elementos Aleatórios)
##############################################################################
Gerando vetor com 50.000 números inteiros aleatórios (Random seed = 42)...
Vetor mestre gerado com sucesso!

Executando aquecimento prévio da JVM (Warm-up)... Concluído!

Iniciando medições com System.nanoTime()...
-> Executando Bubble Sort... Tempo: 1477,45 ms | Validação: OK
-> Executando Selection Sort... Tempo: 586,04 ms | Validação: OK
-> Executando Merge Sort... Tempo: 8,98 ms | Validação: OK

==========================================================================================
   TABELA RESUMO DE DESEMPENHO E COMPLEXIDADE TEORICA
==========================================================================================
Algoritmo        | Tempo (ms)     | Melhor Caso  | Caso Medio   | Pior Caso    | Memoria   
------------------------------------------------------------------------------------------
Bubble Sort      |     1477,45 ms | O(n)         | O(n^2)       | O(n^2)       | O(1)      
Selection Sort   |      586,04 ms | O(n^2)       | O(n^2)       | O(n^2)       | O(1)      
Merge Sort       |        8,98 ms | O(n log n)   | O(n log n)   | O(n log n)   | O(n)      
==========================================================================================

CONCLUSAO PRATICA:
- O Merge Sort (O(n log n)) foi aproximadamente 164x mais rapido que os algoritmos quadraticos O(n^2)!
- Isto demonstra o impacto colossal da escolha algoritmica sobre grandes volumes de dados.
==========================================================================================
```
