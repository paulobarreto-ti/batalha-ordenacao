public interface SortingAlgorithm {
    void sort(int[] array);
    long getComparisons();
    long getSwaps();
    long getExecutionTime();
    boolean isSorted(int[] array);
    
    // Métodos auxiliares para automação dos testes e relatórios
    String getName();
    boolean isQuadratic();
}