public class MergeSort implements SortingAlgorithm {
    private long comparisons;
    private long swaps;
    private long executionTime;

    @Override
    public void sort(int[] array) {
        comparisons = 0;
        swaps = 0;
        long startTime = System.nanoTime();

        if (array.length > 1) {
            mergeSort(array, 0, array.length - 1);
        }

        executionTime = System.nanoTime() - startTime;
    }

    private void mergeSort(int[] array, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSort(array, left, mid);
            mergeSort(array, mid + 1, right);
            merge(array, left, mid, right);
        }
    }

    private void merge(int[] array, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] L = new int[n1];
        int[] R = new int[n2];

        System.arraycopy(array, left, L, 0, n1);
        System.arraycopy(array, mid + 1, R, 0, n2);

        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            comparisons++;
            if (L[i] <= R[j]) {
                array[k++] = L[i++];
            } else {
                array[k++] = R[j++];
            }
            swaps++;
        }

        while (i < n1) {
            array[k++] = L[i++];
            swaps++;
        }

        while (j < n2) {
            array[k++] = R[j++];
            swaps++;
        }
    }

    @Override public long getComparisons() { return comparisons; }
    @Override public long getSwaps() { return swaps; }
    @Override public long getExecutionTime() { return executionTime; }
    @Override public String getName() { return "Merge Sort"; }
    @Override public boolean isQuadratic() { return false; }

    @Override
    public boolean isSorted(int[] array) {
        for (int i = 0; i < array.length - 1; i++) {
            if (array[i] > array[i + 1]) return false;
        }
        return true;
    }
}
