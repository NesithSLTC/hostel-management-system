/**
 * ResidentSortAlgorithms.java
 *
 * Task 3 - Sorting Algorithms. Each method sorts a plain Resident[] array
 * ascending by checkOutDate (assumes "YYYY-MM-DD" format so plain String
 * comparison gives correct chronological order — adjust compareStrings()
 * if your checkOutDate format is different, e.g. "DD/MM/YYYY" would need
 * a custom parser instead of a straight String compare).
 *
 * No java.util.Collections/Arrays.sort used anywhere — every algorithm
 * is written by hand so it counts as your own work for the report.
 */
public class ResidentSortAlgorithms {

    // ---- Member 2: Bubble Sort — O(n^2) worst/avg, O(n) best (already sorted) ----
    public static void bubbleSort(Resident[] residents) {
        int n = residents.length;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (residents[j].getCheckOutDate().compareTo(residents[j + 1].getCheckOutDate()) > 0) {
                    Resident temp = residents[j];
                    residents[j] = residents[j + 1];
                    residents[j + 1] = temp;
                    swapped = true;
                }
            }
            // If a full pass made no swaps, the array is already sorted — stop early.
            if (!swapped) break;
        }
    }

    // ---- Member 4: Insertion Sort — O(n^2) worst, O(n) if nearly sorted ----
    public static void insertionSort(Resident[] residents) {
        for (int i = 1; i < residents.length; i++) {
            Resident key = residents[i];
            int j = i - 1;
            while (j >= 0 && residents[j].getCheckOutDate().compareTo(key.getCheckOutDate()) > 0) {
                residents[j + 1] = residents[j];
                j--;
            }
            residents[j + 1] = key;
        }
    }

    // ---- Member 3: Selection Sort — O(n^2) always, fewer swaps than Bubble ----
    public static void selectionSort(Resident[] residents) {
        int n = residents.length;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (residents[j].getCheckOutDate().compareTo(residents[minIndex].getCheckOutDate()) < 0) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                Resident temp = residents[i];
                residents[i] = residents[minIndex];
                residents[minIndex] = temp;
            }
        }
    }

    // ---- Member 5: Merge Sort — O(n log n) always, needs extra array space ----
    public static void mergeSort(Resident[] residents) {
        if (residents.length < 2) return;
        mergeSortRec(residents, 0, residents.length - 1);
    }

    private static void mergeSortRec(Resident[] residents, int left, int right) {
        if (left >= right) return;
        int mid = (left + right) / 2;
        mergeSortRec(residents, left, mid);
        mergeSortRec(residents, mid + 1, right);
        merge(residents, left, mid, right);
    }

    private static void merge(Resident[] residents, int left, int mid, int right) {
        Resident[] leftPart = new Resident[mid - left + 1];
        Resident[] rightPart = new Resident[right - mid];
        for (int i = 0; i < leftPart.length; i++) leftPart[i] = residents[left + i];
        for (int i = 0; i < rightPart.length; i++) rightPart[i] = residents[mid + 1 + i];

        int i = 0, j = 0, k = left;
        while (i < leftPart.length && j < rightPart.length) {
            if (leftPart[i].getCheckOutDate().compareTo(rightPart[j].getCheckOutDate()) <= 0) {
                residents[k++] = leftPart[i++];
            } else {
                residents[k++] = rightPart[j++];
            }
        }
        while (i < leftPart.length) residents[k++] = leftPart[i++];
        while (j < rightPart.length) residents[k++] = rightPart[j++];
    }

    // ---- Member 6: Quick Sort — O(n log n) avg, O(n^2) worst (bad pivot choices) ----
    public static void quickSort(Resident[] residents) {
        if (residents.length < 2) return;
        quickSortRec(residents, 0, residents.length - 1);
    }

    private static void quickSortRec(Resident[] residents, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(residents, low, high);
            quickSortRec(residents, low, pivotIndex - 1);
            quickSortRec(residents, pivotIndex + 1, high);
        }
    }

    private static int partition(Resident[] residents, int low, int high) {
        String pivot = residents[high].getCheckOutDate();
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (residents[j].getCheckOutDate().compareTo(pivot) <= 0) {
                i++;
                Resident temp = residents[i];
                residents[i] = residents[j];
                residents[j] = temp;
            }
        }
        Resident temp = residents[i + 1];
        residents[i + 1] = residents[high];
        residents[high] = temp;
        return i + 1;
    }
}
