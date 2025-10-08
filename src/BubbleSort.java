package src;
import java.util.Arrays;
public class BubbleSort {
    public int[] bubbleSort(int[] arr, int iterations) {

        //Jika array kosong, maka akan langsung dikembalikan
        if (arr == null) {
            return null;
        }

        int n = arr.length;

        // Jika jumlah iterasi <= 0, array tidak akan diubah
        if (iterations <= 0) {
            return Arrays.copyOf(arr, arr.length);
        }

        //Jumlah iterasi tidak boleh lebih dari n-1
        int jumlahIterasi = Math.min(iterations, Math.max(0, n-1));

        //Melakukan bubble sort sebanyak jumlah iterasi yang diinginkan
        for (int pass = 0; pass < jumlahIterasi; pass++) {
            for (int i = 0; i < n - 1; i++) {

                // Jika elemen saat ini lebih besar dari elemen berikutnya, maka posisi akan ditukar
                if(arr[i] > arr[i+1]) {
                    int temp = arr[i];
                    arr[i] = arr[i + 1];
                    arr[i + 1] = temp;
                }
            }
        }

        //Mengembalikan array yang sudah diurutkan sesuai dengan jumlah iterasi
        return arr;
    }
}
