public class InsertionSort implements SortingAlgorithm {
    private long comparisons;
    private long swaps;
    private long executionTime;

    @Override
    public void sort(int[] array) {
        comparisons = 0;
        swaps = 0;
        long startTime = System.nanoTime();

        int n = array.length;
        for (int i = 1; i < n; i++) {
            int key = array[i];
            int j = i - 1;

            while (j >= 0) {
                comparisons++;
                if (array[j] > key) {
                    array[j + 1] = array[j];
                    swaps++;
                    j--;
                } else {
                    break;
                }
            }
            array[j + 1] = key;
        }

        executionTime = System.nanoTime() - startTime;
    }

    @Override public long getComparisons() { return comparisons; }
    @Override public long getSwaps() { return swaps; }
    @Override public long getExecutionTime() { return executionTime; }
    @Override public String getName() { return "Insertion Sort"; }
    @Override public boolean isQuadratic() { return true; }

    @Override
    public boolean isSorted(int[] array) {
        for (int i = 0; i < array.length - 1; i++) {
            if (array[i] > array[i + 1]) return false;
        }
        return true;
    }
}
