package org.example;

import java.util.Arrays;
import java.util.Random;

public class Main {

    // Counters for the dominant operation: Comparisons
    static long mergeComparisons = 0;
    static long quickComparisons = 0;
    static long heapComparisons = 0;

    public static void main(String[] args) {
        int[] sizes = {1000, 10000, 25000, 50000, 75000, 100000};
        Random rand = new Random();

        System.out.println("Size, Algorithm, Time(ms), Comparisons");

        for (int size : sizes) {
            int[] originalArray = new int[size];
            for (int i = 0; i < size; i++) {
                originalArray[i] = rand.nextInt(1000000); // Random elements
            }

            // Clone to ensure we compare apples to apples
            int[] arrForMerge = Arrays.copyOf(originalArray, size);
            int[] arrForQuick = Arrays.copyOf(originalArray, size);
            int[] arrForHeap = Arrays.copyOf(originalArray, size);

            // --- MERGE SORT ---
            mergeComparisons = 0;
            long startMerge = System.currentTimeMillis();
            mergeSort(arrForMerge, 0, arrForMerge.length - 1);
            long endMerge = System.currentTimeMillis();
            System.out.println(size + ", MergeSort, " + (endMerge - startMerge) + ", " + mergeComparisons);

            // --- QUICK SORT ---
            quickComparisons = 0;
            long startQuick = System.currentTimeMillis();
            quickSort(arrForQuick, 0, arrForQuick.length - 1);
            long endQuick = System.currentTimeMillis();
            System.out.println(size + ", QuickSort, " + (endQuick - startQuick) + ", " + quickComparisons);

            // --- HEAP SORT ---
            heapComparisons = 0;
            long startHeap = System.currentTimeMillis();
            heapSort(arrForHeap);
            long endHeap = System.currentTimeMillis();
            System.out.println(size + ", HeapSort, " + (endHeap - startHeap) + ", " + heapComparisons);
        }
    }

    // --- MERGE SORT IMPLEMENTATION ---
    public static void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    private static void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;
        int[] L = new int[n1];
        int[] R = new int[n2];

        for (int i = 0; i < n1; ++i) L[i] = arr[left + i];
        for (int j = 0; j < n2; ++j) R[j] = arr[mid + 1 + j];

        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            mergeComparisons++;
            if (L[i] <= R[j]) {
                arr[k] = L[i];
                i++;
            } else {
                arr[k] = R[j];
                j++;
            }
            k++;
        }
        while (i < n1) { arr[k] = L[i]; i++; k++; }
        while (j < n2) { arr[k] = R[j]; j++; k++; }
    }

    // --- QUICK SORT IMPLEMENTATION ---
    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            quickComparisons++;
            if (arr[j] <= pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }

    // --- HEAP SORT IMPLEMENTATION ---
    public static void heapSort(int[] arr) {
        int n = arr.length;
        for (int i = n / 2 - 1; i >= 0; i--)
            heapify(arr, n, i);
        for (int i = n - 1; i > 0; i--) {
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;
            heapify(arr, i, 0);
        }
    }

    private static void heapify(int[] arr, int n, int i) {
        int largest = i;
        int l = 2 * i + 1;
        int r = 2 * i + 2;

        heapComparisons++;
        if (l < n && arr[l] > arr[largest]) largest = l;

        heapComparisons++;
        if (r < n && arr[r] > arr[largest]) largest = r;

        if (largest != i) {
            int swap = arr[i];
            arr[i] = arr[largest];
            arr[largest] = swap;
            heapify(arr, n, largest);
        }
    }
}