import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Locale;
import java.util.Random;

public class Main {
    private static final int[] SIZES = {100, 1000, 5000, 10000, 50000, 100000};
    private static final String[] SCENARIOS = {"Aleatorio", "Ordenado", "Inversamente Ordenado"};
    private static final int RUNS = 5;

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        SortingAlgorithm[] algorithms = {
            new BubbleSort(),
            new InsertionSort(),
            new SelectionSort(),
            new MergeSort(),
            new QuickSort()
        };

        String csvFile = "resultados.csv";

        try (PrintWriter writer = new PrintWriter(new FileWriter(csvFile))) {
            writer.println("Algoritmo,Cenario,Tamanho_N,Tempo_Medio_ns,Tempo_Medio_ms,Comparacoes_Medias,Trocas_Medias");
            System.out.println("Iniciando bateria de testes...\n");

            for (String scenario : SCENARIOS) {
                for (int size : SIZES) {
                    int[] baseArray = generateArray(size, scenario);

                    for (SortingAlgorithm algo : algorithms) {
                        if (algo.isQuadratic() && size > 50000) {
                            continue;
                        }

                        long totalTime = 0;
                        long totalComparisons = 0;
                        long totalSwaps = 0;

                        for (int run = 0; run < RUNS; run++) {
                            int[] copy = Arrays.copyOf(baseArray, baseArray.length);
                            algo.sort(copy);

                            if (!algo.isSorted(copy)) {
                                throw new RuntimeException("Falha na ordenação: " + algo.getName());
                            }

                            if (run > 0) {
                                totalTime += algo.getExecutionTime();
                                totalComparisons += algo.getComparisons();
                                totalSwaps += algo.getSwaps();
                            }
                        }

                        int validRuns = RUNS - 1;
                        long avgTimeNs = totalTime / validRuns;
                        double avgTimeMs = avgTimeNs / 1_000_000.0;
                        long avgComparisons = totalComparisons / validRuns;
                        long avgSwaps = totalSwaps / validRuns;

                        String line = String.format("%s,%s,%d,%d,%.4f,%d,%d",
                                algo.getName(), scenario, size, avgTimeNs, avgTimeMs, avgComparisons, avgSwaps);
                        
                        writer.println(line);
                        System.out.println(line);
                    }
                }
            }
            System.out.println("\nConcluído! Resultados salvos em: " + csvFile);

        } catch (IOException e) {
            System.err.println("Erro ao salvar CSV: " + e.getMessage());
        }
    }

    private static int[] generateArray(int size, String scenario) {
        int[] arr = new int[size];
        Random rand = new Random(42);

        switch (scenario) {
            case "Aleatorio":
                for (int i = 0; i < size; i++) arr[i] = rand.nextInt(size * 10);
                break;
            case "Ordenado":
                for (int i = 0; i < size; i++) arr[i] = i;
                break;
            case "Inversamente Ordenado":
                for (int i = 0; i < size; i++) arr[i] = size - i;
                break;
        }
        return arr;
    }
}
