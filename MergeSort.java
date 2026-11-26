import java.util.Arrays;

/**
 * Implementação do algoritmo de ordenação Merge Sort (Ordenação por Intercalação).
 * 
 * Disciplina: Estruturas de Dados 2 (Unipê)
 * Professor: Edkallenn (Ed)
 * Integrantes: Felipe de Oliveira e Erick Schinneyder
 * 
 * PARADIGMA: DIVIDIR E CONQUISTAR (Divide and Conquer)
 * 1. Dividir: Quebra o problema dividindo o vetor ao meio sucessivamente até chegarmos
 *    a trechos triviais de tamanho 1.
 * 2. Conquistar: Um subvetor com 0 ou 1 elemento já está ordenado por definição (caso base).
 * 3. Combinar (Intercalar/Merge): Junta dois subvetores vizinhos já ordenados em um único
 *    subvetor também perfeitamente ordenado, repetindo até remontar o vetor original.
 * 
 * CONCEITO TEÓRICO E COMPLEXIDADE:
 * - Complexidade de Tempo (Melhor, Médio e Pior Caso): SEMPRE O(n log n)
 *   POR QUE É SEMPRE O(n log n)?
 *   A etapa de divisão sempre reduz o tamanho do problema pela metade, gerando uma árvore
 *   de recursão com profundidade de log₂ n níveis.
 *   Em cada um desses níveis, o processo de intercalação (merge) percorre e compara exatamente
 *   'n' elementos para combiná-los.
 *   Multiplicando o custo por nível (n) pela quantidade de níveis (log n), temos a garantia
 *   matemática de O(n log n) em qualquer situação, independente da ordenação original dos dados.
 * 
 * - Complexidade de Espaço Adicional: O(n)
 *   Diferente do Bubble Sort e Selection Sort (que são in-place e gastam O(1)),
 *   o Merge Sort necessita de um vetor auxiliar durante a fase de intercalação para armazenar
 *   temporariamente os elementos mesclados antes de copiá-los de volta para o vetor original.
 *   Esse custo de memória é o trade-off para se obter uma performance assintótica excelente e estável.
 */
public class MergeSort {

    /**
     * Ponto de entrada padrão para o Merge Sort (sem exibição de passos no terminal).
     * 
     * @param v Vetor de inteiros a ser ordenado.
     */
    public static void sort(int[] v) {
        sort(v, false);
    }

    /**
     * Ponto de entrada para o Merge Sort com suporte a modo verboso.
     * 
     * @param v       Vetor de inteiros a ser ordenado.
     * @param verbose Se verdadeiro, imprime no console cada divisão e junção (merge).
     */
    public static void sort(int[] v, boolean verbose) {
        // Validação defensiva: vetores nulos ou com até 1 elemento já estão trivialmente ordenados.
        if (v == null || v.length <= 1) {
            return;
        }
        // Inicia a recursão cobrindo o vetor inteiro, do índice 0 até o último (v.length - 1):
        sort(v, 0, v.length - 1, verbose);
    }

    /**
     * Método recursivo auxiliar que divide o vetor e orquestra a conquista.
     * 
     * @param v       Vetor original sendo ordenado.
     * @param esq     Índice inicial do subvetor atual.
     * @param dir     Índice final do subvetor atual.
     * @param verbose Se verdadeiro, detalha divisões e junções no terminal.
     */
    private static void sort(int[] v, int esq, int dir, boolean verbose) {
        // =========================================================================
        // CASO BASE EXPLÍCITO:
        // POR QUE 'esq >= dir'?
        // Se o índice da esquerda for igual ao da direita (esq == dir), o subvetor
        // contém exatamente 1 elemento.
        // Se for maior (esq > dir), o subvetor está vazio.
        // Um conjunto com 0 ou 1 elemento já se encontra perfeitamente ordenado por definição,
        // logo interrompemos a recursão imediatamente (condição de parada indispensável
        // para evitar StackOverflowError).
        // =========================================================================
        if (esq >= dir) {
            return;
        }

        // =========================================================================
        // CÁLCULO DO PONTO MÉDIO SEM OVERFLOW:
        // POR QUE NÃO USAR '(esq + dir) / 2'?
        // Em Java, os inteiros (int) possuem limite máximo de 2.147.483.647 (Integer.MAX_VALUE).
        // Se 'esq' e 'dir' forem índices muito grandes cuja soma ultrapasse esse limite,
        // ocorrerá um estouro de representação numérica (arithmetic overflow), resultando
        // em um número negativo indesejado e causando ArrayIndexOutOfBoundsException.
        // A expressão alternativa: 'esq + (dir - esq) / 2' é matematicamente equivalente,
        // mas subtrai primeiro, garantindo que o valor intermediário nunca ultrapasse 'dir',
        // tornando o cálculo 100% seguro contra overflow!
        // =========================================================================
        int meio = esq + (dir - esq) / 2;

        if (verbose) {
            System.out.printf("  [Divisão] Intervalo [%d..%d] (tam=%d) -> quebrado em [%d..%d] e [%d..%d]%n",
                    esq, dir, (dir - esq + 1), esq, meio, meio + 1, dir);
        }

        // FASE 1: DIVISÃO RECURSIVA DA METADE ESQUERDA
        sort(v, esq, meio, verbose);

        // FASE 2: DIVISÃO RECURSIVA DA METADE DIREITA
        sort(v, meio + 1, dir, verbose);

        // FASE 3: COMBINAÇÃO / INTERCALAÇÃO (MERGE)
        // Uma vez que as duas metades estão ordenadas recursivamente, mesclamos ambas.
        merge(v, esq, meio, dir, verbose);
    }

    /**
     * Intercala (mescla) dois subvetores adjacentes previamente ordenados:
     * - Subvetor 1: posições de 'esq' até 'meio'
     * - Subvetor 2: posições de 'meio + 1' até 'dir'
     * 
     * @param v       Vetor principal a ser modificado.
     * @param esq     Início do primeiro subvetor.
     * @param meio    Fim do primeiro subvetor.
     * @param dir     Fim do segundo subvetor.
     * @param verbose Se verdadeiro, imprime a junção dos trechos no console.
     */
    private static void merge(int[] v, int esq, int meio, int dir, boolean verbose) {
        // POR QUE CRIAR UM VETOR AUXILIAR?
        // Ao comparar os elementos da esquerda com os da direita, precisamos armazenar
        // os menores valores ordenadamente sem sobrescrever dados que ainda não foram avaliados
        // no vetor original 'v'. Por isso, usamos este buffer temporário.
        int tamanho = dir - esq + 1;
        int[] aux = new int[tamanho];

        // Ponteiros de rastreamento:
        // 'i' percorre a fatia da esquerda [esq .. meio]
        int i = esq;
        // 'j' percorre a fatia da direita [meio + 1 .. dir]
        int j = meio + 1;
        // 'k' é o índice de preenchimento do vetor auxiliar 'aux'
        int k = 0;

        // Compara os elementos das duas metades e insere o menor no vetor auxiliar:
        while (i <= meio && j <= dir) {
            // Usamos '<=' para garantir a estabilidade do algoritmo (elementos iguais mantêm a ordem original):
            if (v[i] <= v[j]) {
                aux[k++] = v[i++];
            } else {
                aux[k++] = v[j++];
            }
        }

        // Se ainda restarem elementos na metade esquerda, copiamos todos para o vetor auxiliar:
        // (Isso ocorre quando todos os elementos da metade direita eram menores que os restantes da esquerda)
        while (i <= meio) {
            aux[k++] = v[i++];
        }

        // Se ainda restarem elementos na metade direita, copiamos todos para o vetor auxiliar:
        while (j <= dir) {
            aux[k++] = v[j++];
        }

        // COPIANDO DE VOLTA PARA O VETOR ORIGINAL:
        // POR QUE o deslocamento é 'esq + idx'?
        // Porque o vetor auxiliar 'aux' sempre começa no índice 0, enquanto o subvetor
        // que estamos reconstruindo dentro de 'v' começa na posição 'esq'.
        for (int idx = 0; idx < tamanho; idx++) {
            v[esq + idx] = aux[idx];
        }

        if (verbose) {
            // Cria uma fatia visual do trecho que acabou de ser mesclado para exibir claramente no console:
            int[] trechoMesclado = Arrays.copyOfRange(v, esq, dir + 1);
            System.out.printf("  [Junção / Merge] Intercalado [%d..%d]: %s%n",
                    esq, dir, Arrays.toString(trechoMesclado));
        }
    }
}
