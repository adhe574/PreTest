package src;

import java.util.Arrays;

public class SelectionSort {

    public int[] selectionSort(int[] arr, int iterations) {

        // Jika array kosong, langsung dikembalikan
        if (arr == null) {
            return null;
        }

        int n = arr.length;

        // Jika jumlah iterasi <= 0, array tidak diubah
        if (iterations <= 0) {
            return Arrays.copyOf(arr, arr.length);
        }

        // Tentukan jumlah iterasi maksimum
        int jumlahIterasi = Math.min(iterations, n - 1);

        // Proses selection sort sesuai jumlah iterasi
        for (int i = 0; i < jumlahIterasi; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }

            // Tukar elemen terkecil ke posisi i
            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }

        return arr;
    }
}
