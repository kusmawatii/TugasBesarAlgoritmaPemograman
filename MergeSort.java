
public class MergeSort {

    // Menghitung jumlah perbandingan
    private static long jumlahPerbandingan = 0;

    // Fungsi utama Merge Sort
    public static long sort(int[] data) {

        jumlahPerbandingan = 0;

        if (data == null || data.length <= 1) {
            return jumlahPerbandingan;
        }

        int[] temp = new int[data.length];

        mergeSort(data, temp, 0, data.length - 1);

        return jumlahPerbandingan;
    }

    // Membagi array menjadi beberapa bagian
    private static void mergeSort(
            int[] data, int[] temp, int kiri, int kanan) {

        if (kiri < kanan) {

            int tengah = kiri + (kanan - kiri) / 2;

            // Mengurutkan bagian kiri
            mergeSort(data, temp, kiri, tengah);

            // Mengurutkan bagian kanan
            mergeSort(data, temp, tengah + 1, kanan);

            // Menggabungkan kedua bagian
            merge(data, temp, kiri, tengah, kanan);
        }
    }

    // Menggabungkan dua bagian array
    private static void merge(
            int[] data, int[] temp,
            int kiri, int tengah, int kanan) {

        int i = kiri;
        int j = tengah + 1;
        int k = kiri;

        while (i <= tengah && j <= kanan) {

            // Menghitung perbandingan dua elemen
            jumlahPerbandingan++;

            if (data[i] <= data[j]) {
                temp[k] = data[i];
                i++;
            } else {
                temp[k] = data[j];
                j++;
            }

            k++;
        }

        // Menyalin sisa bagian kiri
        while (i <= tengah) {
            temp[k] = data[i];
            i++;
            k++;
        }

        // Menyalin sisa bagian kanan
        while (j <= kanan) {
            temp[k] = data[j];
            j++;
            k++;
        }

        // Menyalin hasil penggabungan ke array utama
        for (int x = kiri; x <= kanan; x++) {
            data[x] = temp[x];
        }
    }

    // Program pengujian Merge Sort
    public static void main(String[] args) {

        int[] data = {
                150000, 75000, 250000,
                100000, 500000, 200000
        };

        System.out.println("MERGE SORT");
        System.out.println("Data sebelum sorting:");

        for (int nilai : data) {
            System.out.print(nilai + " ");
        }

        long startTime = System.nanoTime();

        long perbandingan = sort(data);

        long endTime = System.nanoTime();

        System.out.println("\n\nData setelah sorting:");

        for (int nilai : data) {
            System.out.print(nilai + " ");
        }

        System.out.println("\n\nJumlah perbandingan: "
                + perbandingan);

        System.out.println("Waktu eksekusi: "
                + (endTime - startTime) + " ns");
    }
}
