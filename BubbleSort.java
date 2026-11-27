public class BubbleSort implements SortingAlgorithm {
    private long comparisons;
    private long swaps;
    private long executionTime;

    @Override
    public void sort(int[] array) {
        comparisons = 0;
        swaps = 0;
        long startTime = System.nanoTime();

        int n = array.length;
        boolean swapped;
        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                comparisons++;
                if (array[j] > array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    swaps++;
                    swapped = true;
                }
            }
            if (!swapped) break;
        }

        executionTime = System.nanoTime() - startTime;
    }

    @Override public long getComparisons() { return comparisons; }
    @Override public long getSwaps() { return swaps; }
    @Override public long getExecutionTime() { return executionTime; }
    @Override public String getName() { return "Bubble Sort"; }
    @Override public boolean isQuadratic() { return true; }

    @Override
    public boolean isSorted(int[] array) {
        for (int i = 0; i < array.length - 1; i++) {
            if (array[i] > array[i + 1]) return false;
        }
        return true;
    }
}
