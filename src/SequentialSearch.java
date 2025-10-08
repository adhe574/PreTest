package src;

public class SequentialSearch {

    public int[] sequentialSearch(int[] arr, int target) {

        // Jika array null, kembalikan null
        if (arr == null) {
            return null;
        }

        int index = -1;
        int iterations = 0;

        // Lakukan pencarian linear (sequential search)
        for (int i = 0; i < arr.length; i++) {
            iterations++; // hitung setiap langkah

            if (arr[i] == target) {
                index = i;
                break; // stop jika ditemukan
            }
        }

        // kembalikan hasil dalam format {index, jumlah iterasi}
        return new int[] { index, iterations };
    }
}
