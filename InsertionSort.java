public class InsertionSort {

    private static long jumlahPerbandingan;

    // Fungsi utama Insertion Sort
    public static long sort(int[] data) {

        jumlahPerbandingan = 0;

        if (data == null || data.length <= 1) {
            return jumlahPerbandingan;
        }

        for (int i = 1; i < data.length; i++) {

            int key = data[i];
            int j = i - 1;

            while (j >= 0) {

                // Menghitung perbandingan dua elemen
                jumlahPerbandingan++;

                if (data[j] > key) {

                    data[j + 1] = data[j];
                    j--;

                } else {
                    break;
                }
            }

            // Menyisipkan key pada posisi yang tepat
            data[j + 1] = key;
        }

        return jumlahPerbandingan;
    }
}