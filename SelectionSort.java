import java.util.Arrays;

/**
 * Implementação do algoritmo de ordenação Selection Sort (Ordenação por Seleção).
 * 
 * Disciplina: Estruturas de Dados 2 (Unipê)
 * Professor: Edkallenn (Ed)
 * Integrantes: Felipe de Oliveira e Erick Schinneyder
 * 
 * CONCEITO TEÓRICO E COMPLEXIDADE:
 * O Selection Sort divide logicamente o vetor em duas partes:
 * 1. Uma sublista à esquerda já ordenada.
 * 2. Uma sublista à direita ainda não ordenada.
 * Em cada iteração, ele busca (seleciona) o menor elemento da sublista não ordenada
 * e o troca de posição com o primeiro elemento dessa sublista restante.
 * 
 * - Complexidade de Tempo (Melhor, Médio e Pior Caso): SEMPRE O(n²)
 *   Diferente do Bubble Sort com flag, o Selection Sort SEMPRE faz varredura completa
 *   pelo restante do vetor para garantir qual é o menor elemento.
 *   O número de comparações é sempre fixo em (n * (n - 1)) / 2, independentemente
 *   de o vetor estar inicialmente ordenado, invertido ou aleatório.
 * 
 * - Número de Trocas: No máximo n - 1 trocas (Linear: O(n))
 *   Esta é a grande vantagem técnica do Selection Sort em relação ao Bubble Sort.
 *   Enquanto o Bubble Sort pode fazer até O(n²) trocas na memória, o Selection Sort
 *   faz no máximo 1 troca por passada (n - 1 trocas no total).
 *   POR QUE ISSO É IMPORTANTE?
 *   Em cenários de hardware onde a escrita em memória secundária (como memórias Flash/EEPROM)
 *   é muito mais lenta ou tem vida útil limitada por ciclos de gravação, minimizar
 *   a quantidade de escritas (trocas) é altamente benéfico.
 * 
 * - Espaço de Memória Adicional: O(1)
 *   Algoritmo in-place, consome memória constante além do vetor original.
 */
public class SelectionSort {

    /**
     * Sobrecarga padrão do Selection Sort (sem exibição de passos no terminal).
     * 
     * @param v Vetor de inteiros a ser ordenado.
     */
    public static void sort(int[] v) {
        sort(v, false);
    }

    /**
     * Ordena o vetor utilizando o algoritmo Selection Sort, com opção de modo verboso.
     * 
     * @param v       Vetor de inteiros a ser ordenado.
     * @param verbose Se verdadeiro, imprime no console cada seleção, troca efetuada e o estado do vetor.
     */
    public static void sort(int[] v, boolean verbose) {
        // Validação defensiva: vetores nulos ou com até 1 elemento já estão ordenados.
        if (v == null || v.length <= 1) {
            return;
        }

        int n = v.length;

        // LAÇO EXTERNO:
        // POR QUE 'i' vai de 0 até n - 2 (isto é, i < n - 1)?
        // Porque quando selecionamos e posicionamos corretamente os primeiros n - 1 elementos,
        // o último elemento restante (no índice n - 1) obrigatoriamente já estará no seu devido lugar,
        // tornando redundante uma última passada para ele sozinho.
        for (int i = 0; i < n - 1; i++) {

            // DEFINIÇÃO DO CANDIDATO A MENOR ELEMENTO:
            // POR QUE assumir 'menorIndice = i' no início de cada ciclo?
            // Porque até examinarmos o restante do vetor, o elemento na posição corrente 'i'
            // é a nossa melhor estimativa de menor valor da fatia restante [i..n-1].
            int menorIndice = i;

            // LAÇO INTERNO (Busca linear pelo menor elemento restante):
            // POR QUE 'j' inicia em 'i + 1'?
            // Porque os índices de 0 até i - 1 já pertencem à porção ordenada e não devem ser alterados.
            // Além disso, comparar 'v[i]' com ele mesmo seria um trabalho inútil, logo iniciamos em 'i + 1'.
            for (int j = i + 1; j < n; j++) {
                // Se encontrarmos algum elemento menor do que o atual menor conhecido:
                if (v[j] < v[menorIndice]) {
                    // Atualizamos o índice que aponta para a posição do novo menor valor:
                    menorIndice = j;
                }
            }

            // OTIMIZAÇÃO DA TROCA:
            // POR QUE checar 'menorIndice != i' antes de trocar?
            // Se o menor elemento já estava na posição correta 'i', trocar v[i] com v[i]
            // seria uma operação de escrita desnecessária na memória.
            // Essa condição garante que só haverá troca física quando houver de fato um elemento menor adiante.
            if (menorIndice != i) {
                int temp = v[i];
                v[i] = v[menorIndice];
                v[menorIndice] = temp;

                // MODO VERBOSO:
                // Exibe os detalhes da seleção e troca para demonstração didática.
                if (verbose) {
                    System.out.printf("  [Passo %d] Menor encontrado: %d na pos %d -> Troca com v[%d]=%d => %s%n",
                            (i + 1), v[i], menorIndice, i, temp, Arrays.toString(v));
                }
            } else if (verbose) {
                System.out.printf("  [Passo %d] Elemento v[%d]=%d já é o menor do trecho restante. Nenhuma troca necessária.%n",
                        (i + 1), i, v[i]);
            }
        }
    }
}
