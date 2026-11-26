import java.util.Arrays;

/**
 * Implementação do algoritmo de ordenação Bubble Sort (Ordenação por Bolha).
 * 
 * Disciplina: Estruturas de Dados 2 (Unipê)
 * Professor: Edkallenn (Ed)
 * Integrantes: Felipe de Oliveira e Erick Schinneyder
 * 
 * CONCEITO TEÓRICO E COMPLEXIDADE:
 * O Bubble Sort funciona comparando elementos adjacentes (vizinhos) e trocando-os
 * de posição caso estejam fora de ordem. A cada passagem pelo vetor, o maior elemento
 * da parte não ordenada "flutua" como uma bolha até sua posição final no final do vetor.
 * 
 * - Melhor Caso: O(n)
 *   Ocorre quando o vetor já está previamente ordenado. Graças à flag de otimização
 *   'trocou', o algoritmo percorre o vetor apenas uma única vez, percebe que nenhuma troca
 *   foi realizada e encerra imediatamente em O(n) comparações e 0 trocas.
 * 
 * - Pior Caso: O(n²)
 *   Ocorre quando o vetor está em ordem decrescente (ordem inversa). Nesse cenário,
 *   são necessárias (n * (n - 1)) / 2 comparações e o mesmo número de trocas,
 *   resultando em complexidade quadrática O(n²).
 * 
 * - Caso Médio: O(n²)
 *   Para dados distribuídos aleatoriamente, o número de comparações e trocas
 *   continua na ordem quadrática O(n²).
 * 
 * - Espaço de Memória Adicional: O(1)
 *   É um algoritmo in-place (ordenação no próprio vetor), utilizando apenas variáveis
 *   auxiliares simples para controle e troca, sem alocar memória proporcional a 'n'.
 */
public class BubbleSort {

    /**
     * Sobrecarga padrão do Bubble Sort (sem exibição de passos no terminal).
     * 
     * @param v Vetor de inteiros a ser ordenado.
     */
    public static void sort(int[] v) {
        sort(v, false);
    }

    /**
     * Ordena o vetor utilizando o algoritmo Bubble Sort, com opção de modo verboso.
     * 
     * @param v       Vetor de inteiros a ser ordenado.
     * @param verbose Se verdadeiro, imprime no console cada troca efetuada e o estado do vetor.
     */
    public static void sort(int[] v, boolean verbose) {
        // Validação defensiva: se o vetor for nulo ou tiver 0 ou 1 elemento,
        // ele já é considerado trivialmente ordenado, dispensando qualquer processamento.
        if (v == null || v.length <= 1) {
            return;
        }

        int n = v.length;

        // LAÇO EXTERNO (Passadas):
        // POR QUE 'i' vai de 0 até n - 1?
        // Porque em um vetor de tamanho 'n', são necessárias no máximo n - 1 passadas
        // completas para garantir que todos os elementos estejam ordenados.
        for (int i = 0; i < n - 1; i++) {

            // FLAG DE OTIMIZAÇÃO:
            // POR QUE usar a variável booleana 'trocou'?
            // Essa flag é o segredo para atingir o melhor caso O(n). Se passarmos por
            // todos os vizinhos do vetor e nenhuma troca acontecer, significa que todos
            // os pares adjacentes já estão na ordem correta: v[j] <= v[j+1].
            // Portanto, o vetor inteiro já está ordenado e podemos interromper o algoritmo cedo (early return),
            // economizando milhares ou milhões de iterações desnecessárias.
            boolean trocou = false;

            // LAÇO INTERNO (Comparações de vizinhos):
            // POR QUE a condição de parada é 'j < n - 1 - i'?
            // 1. Usamos 'n - 1' porque acessamos 'v[j + 1]'; se fôssemos até 'n - 1',
            //    'j + 1' geraria ArrayIndexOutOfBoundsException no último elemento.
            // 2. Subtraímos '- i' porque a cada iteração do laço externo 'i', o i-ésimo
            //    maior elemento já flutuou e assentou definitivamente na sua posição final
            //    no final do vetor. Não há necessidade de reexaminar posições que já estão
            //    garantidamente ordenadas.
            for (int j = 0; j < n - 1 - i; j++) {

                // Compara o elemento atual com seu vizinho imediato à direita:
                if (v[j] > v[j + 1]) {
                    // REALIZAÇÃO DA TROCA (SWAP):
                    // POR QUE usamos uma variável temporária 'temp'?
                    // Precisamos guardar o valor de v[j] antes de sobrescrevê-lo com v[j+1],
                    // caso contrário perderíamos o dado original de v[j].
                    int temp = v[j];
                    v[j] = v[j + 1];
                    v[j + 1] = temp;

                    // Marcamos que houve pelo menos uma troca nesta passagem:
                    trocou = true;

                    // MODO VERBOSO:
                    // Exibe a troca detalhada para fins didáticos e demonstração em vídeo.
                    if (verbose) {
                        System.out.printf("  [Passo %d] Troca: %d <-> %d => %s%n",
                                (i + 1), v[j + 1], v[j], Arrays.toString(v));
                    }
                }
            }

            // CRITÉRIO DE PARADA ANTECIPADA:
            // Se nenhuma troca ocorreu durante toda a passagem interna, o vetor já está ordenado.
            if (!trocou) {
                if (verbose) {
                    System.out.println("  -> Nenhuma troca necessária nesta passada. Vetor já ordenado precocemente!");
                }
                break;
            }
        }
    }
}
