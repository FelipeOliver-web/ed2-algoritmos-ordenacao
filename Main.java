import java.util.Arrays;
import java.util.Random;

/**
 * Classe principal de demonstração e benchmark dos algoritmos de ordenação:
 * Bubble Sort, Selection Sort e Merge Sort.
 * 
 * Disciplina: Estruturas de Dados 2 (Unipê)
 * Professor: Edkallenn (Ed)
 * Integrantes: Felipe de Oliveira e Erick Schinneyder
 * 
 * ESTRUTURA DO PROGRAMA:
 * - PARTE A: Demonstração didática passo a passo com vetor pequeno (verbose = true).
 * - PARTE B: Comparativo empírico de desempenho com 50.000 inteiros aleatórios (verbose = false).
 */
public class Main {

    public static void main(String[] args) {
        imprimirCabecalho();

        // =====================================================================
        // PARTE A: DEMONSTRAÇÃO COM VETOR PEQUENO E MODO VERBOSO
        // =====================================================================
        executarParteA();

        // =====================================================================
        // PARTE B: COMPARATIVO DE TEMPO COM 50.000 ELEMENTOS
        // =====================================================================
        executarParteB();
    }

    /**
     * Imprime o cabeçalho acadêmico com informações do curso e autores.
     */
    private static void imprimirCabecalho() {
        System.out.println("==============================================================================");
        System.out.println("   UNIPÊ - CENTRO UNIVERSITÁRIO DE JOÃO PESSOA");
        System.out.println("   Disciplina: Estruturas de Dados 2 | Professor: Edkallenn (Ed)");
        System.out.println("   Tema: Algoritmos de Ordenação (Bubble Sort, Selection Sort, Merge Sort)");
        System.out.println("   Integrantes: Felipe de Oliveira e Erick Schinneyder");
        System.out.println("==============================================================================\n");
    }

    /**
     * Parte A: Demonstração detalhada de cada algoritmo com um vetor didático de 5 elementos.
     * Imprime o vetor antes, todos os passos intermediários e o vetor após a ordenação.
     */
    private static void executarParteA() {
        System.out.println("##############################################################################");
        System.out.println("   PARTE A: DEMONSTRAÇÃO DIDÁTICA PASSO A PASSO (Vetor Pequeno)");
        System.out.println("##############################################################################");

        int[] vetorOriginal = {64, 25, 12, 22, 11};
        System.out.println("Vetor Base Original: " + Arrays.toString(vetorOriginal) + "\n");

        // 1. Demonstração do Bubble Sort
        System.out.println("------------------------------------------------------------------------------");
        System.out.println(">>> 1. BUBBLE SORT (Comparações de vizinhos e flutuação do maior)");
        System.out.println("------------------------------------------------------------------------------");
        int[] vBubble = Arrays.copyOf(vetorOriginal, vetorOriginal.length);
        System.out.println("Antes:  " + Arrays.toString(vBubble));
        System.out.println("Passos de execução:");
        BubbleSort.sort(vBubble, true);
        System.out.println("Depois: " + Arrays.toString(vBubble));
        System.out.println("Validação: " + (estaOrdenado(vBubble) ? "[OK] Vetor ordenado com sucesso!" : "[ERRO] Vetor não ordenado!"));
        System.out.println();

        // 2. Demonstração do Selection Sort
        System.out.println("------------------------------------------------------------------------------");
        System.out.println(">>> 2. SELECTION SORT (Seleção do menor e troca direta)");
        System.out.println("------------------------------------------------------------------------------");
        int[] vSelection = Arrays.copyOf(vetorOriginal, vetorOriginal.length);
        System.out.println("Antes:  " + Arrays.toString(vSelection));
        System.out.println("Passos de execução:");
        SelectionSort.sort(vSelection, true);
        System.out.println("Depois: " + Arrays.toString(vSelection));
        System.out.println("Validação: " + (estaOrdenado(vSelection) ? "[OK] Vetor ordenado com sucesso!" : "[ERRO] Vetor não ordenado!"));
        System.out.println();

        // 3. Demonstração do Merge Sort
        System.out.println("------------------------------------------------------------------------------");
        System.out.println(">>> 3. MERGE SORT (Dividir e Conquistar: divisões sucessivas e intercalação)");
        System.out.println("------------------------------------------------------------------------------");
        int[] vMerge = Arrays.copyOf(vetorOriginal, vetorOriginal.length);
        System.out.println("Antes:  " + Arrays.toString(vMerge));
        System.out.println("Passos de execução:");
        MergeSort.sort(vMerge, true);
        System.out.println("Depois: " + Arrays.toString(vMerge));
        System.out.println("Validação: " + (estaOrdenado(vMerge) ? "[OK] Vetor ordenado com sucesso!" : "[ERRO] Vetor não ordenado!"));
        System.out.println();
    }

    /**
     * Parte B: Medição empírica de performance dos 3 algoritmos com 50.000 elementos.
     */
    private static void executarParteB() {
        System.out.println("##############################################################################");
        System.out.println("   PARTE B: BENCHMARK E COMPARATIVO DE TEMPO (50.000 Elementos Aleatórios)");
        System.out.println("##############################################################################");

        final int TAMANHO = 50_000;
        final long SEMENTE = 42L;

        System.out.printf("Gerando vetor com %,d números inteiros aleatórios (Random seed = %d)...%n", TAMANHO, SEMENTE);
        int[] vetorMestre = gerarVetorAleatorio(TAMANHO, SEMENTE);
        System.out.println("Vetor mestre gerado com sucesso!\n");

        // =========================================================================
        // AQUECIMENTO (WARM-UP) DA JVM:
        // POR QUE FAZER O AQUECIMENTO ANTES DE MEDIR O TEMPO REAL?
        // A Máquina Virtual Java (JVM) utiliza compilação Just-In-Time (JIT) e carregamento
        // sob demanda de classes. Na primeira vez que um trecho de código é executado:
        // 1. O ClassLoader ainda precisa carregar os bytecodes na memória.
        // 2. O interpretador da JVM executa o código sem otimizações avançadas.
        // 3. As caches L1/L2/L3 do processador ainda não contêm as instruções aquecidas.
        // Após poucas repetições, o compilador JIT (HotSpot) traduz os trechos mais críticos
        // em código de máquina nativo e otimizado para o processador local.
        // Executar uma rodada inicial de warm-up descarta essas interferências transitórias,
        // garantindo uma medição científica muito mais justa, estável e precisa.
        // =========================================================================
        System.out.print("Executando aquecimento prévio da JVM (Warm-up)... ");
        int[] vetorAquecimento = Arrays.copyOf(vetorMestre, 5_000);
        MergeSort.sort(vetorAquecimento, false);
        System.out.println("Concluído!\n");

        System.out.println("Iniciando medições com System.nanoTime()...");

        // 1. Teste de Desempenho: Bubble Sort
        System.out.print("-> Executando Bubble Sort... ");
        int[] copiaBubble = Arrays.copyOf(vetorMestre, vetorMestre.length);
        long inicioBubble = System.nanoTime();
        BubbleSort.sort(copiaBubble, false);
        long fimBubble = System.nanoTime();
        double tempoBubbleMs = (fimBubble - inicioBubble) / 1_000_000.0;
        boolean ordenadoBubble = estaOrdenado(copiaBubble);
        System.out.printf("Tempo: %.2f ms | Validação: %s%n", tempoBubbleMs, (ordenadoBubble ? "OK" : "ERRO"));

        // 2. Teste de Desempenho: Selection Sort
        System.out.print("-> Executando Selection Sort... ");
        int[] copiaSelection = Arrays.copyOf(vetorMestre, vetorMestre.length);
        long inicioSelection = System.nanoTime();
        SelectionSort.sort(copiaSelection, false);
        long fimSelection = System.nanoTime();
        double tempoSelectionMs = (fimSelection - inicioSelection) / 1_000_000.0;
        boolean ordenadoSelection = estaOrdenado(copiaSelection);
        System.out.printf("Tempo: %.2f ms | Validação: %s%n", tempoSelectionMs, (ordenadoSelection ? "OK" : "ERRO"));

        // 3. Teste de Desempenho: Merge Sort
        System.out.print("-> Executando Merge Sort... ");
        int[] copiaMerge = Arrays.copyOf(vetorMestre, vetorMestre.length);
        long inicioMerge = System.nanoTime();
        MergeSort.sort(copiaMerge, false);
        long fimMerge = System.nanoTime();
        double tempoMergeMs = (fimMerge - inicioMerge) / 1_000_000.0;
        boolean ordenadoMerge = estaOrdenado(copiaMerge);
        System.out.printf("Tempo: %.2f ms | Validação: %s%n", tempoMergeMs, (ordenadoMerge ? "OK" : "ERRO"));

        // Exibição da Tabela Final Formatada
        System.out.println("\n==========================================================================================");
        System.out.println("   TABELA RESUMO DE DESEMPENHO E COMPLEXIDADE TEORICA");
        System.out.println("==========================================================================================");
        System.out.printf("%-16s | %-14s | %-12s | %-12s | %-12s | %-10s%n",
                "Algoritmo", "Tempo (ms)", "Melhor Caso", "Caso Medio", "Pior Caso", "Memoria");
        System.out.println("------------------------------------------------------------------------------------------");
        System.out.printf("%-16s | %11.2f ms | %-12s | %-12s | %-12s | %-10s%n",
                "Bubble Sort", tempoBubbleMs, "O(n)", "O(n^2)", "O(n^2)", "O(1)");
        System.out.printf("%-16s | %11.2f ms | %-12s | %-12s | %-12s | %-10s%n",
                "Selection Sort", tempoSelectionMs, "O(n^2)", "O(n^2)", "O(n^2)", "O(1)");
        System.out.printf("%-16s | %11.2f ms | %-12s | %-12s | %-12s | %-10s%n",
                "Merge Sort", tempoMergeMs, "O(n log n)", "O(n log n)", "O(n log n)", "O(n)");
        System.out.println("==========================================================================================\n");

        System.out.println("CONCLUSAO PRATICA:");
        System.out.printf("- O Merge Sort (O(n log n)) foi aproximadamente %.0fx mais rapido que os algoritmos quadraticos O(n^2)!%n",
                tempoBubbleMs / (tempoMergeMs > 0 ? tempoMergeMs : 1.0));
        System.out.println("- Isto demonstra o impacto colossal da escolha algoritmica sobre grandes volumes de dados.");
        System.out.println("==========================================================================================");
    }

    /**
     * Valida de forma estrita se o vetor está ordenado em ordem crescente.
     * 
     * POR QUE FAZER ESTA VALIDAÇÃO?
     * Em benchmarks de algoritmos, medir tempo de execução não adianta nada se o vetor
     * não tiver sido ordenado corretamente. Este método atua como uma verificação formal
     * de corretude (asserção), percorrendo o vetor em O(n) e garantindo que cada elemento
     * v[i] seja menor ou igual ao seu vizinho v[i + 1].
     * 
     * @param v Vetor a ser testado.
     * @return true se o vetor estiver ordenado, false caso contrário.
     */
    public static boolean estaOrdenado(int[] v) {
        if (v == null || v.length <= 1) {
            return true;
        }
        for (int i = 0; i < v.length - 1; i++) {
            if (v[i] > v[i + 1]) {
                return false;
            }
        }
        return true;
    }

    /**
     * Gera um vetor de inteiros aleatórios utilizando semente fixa para reprodutibilidade.
     * 
     * POR QUE USAR UMA SEMENTE FIXA (new Random(42))?
     * Ao usar uma semente conhecida como '42', a sequência pseudoaleatória gerada
     * é rigorosamente idêntica em qualquer computador. Isso permite que qualquer pessoa
     * (e o professor ao corrigir) execute o programa e obtenha o exato mesmo conjunto de dados
     * para comparação justa dos algoritmos.
     * 
     * @param tamanho Quantidade de elementos a serem gerados.
     * @param semente Semente para inicialização do gerador pseudoaleatório.
     * @return Vetor de inteiros preenchido aleatoriamente.
     */
    private static int[] gerarVetorAleatorio(int tamanho, long semente) {
        Random random = new Random(semente);
        int[] v = new int[tamanho];
        for (int i = 0; i < tamanho; i++) {
            // Gera números inteiros no intervalo [0, 1.000.000):
            v[i] = random.nextInt(1_000_000);
        }
        return v;
    }
}
