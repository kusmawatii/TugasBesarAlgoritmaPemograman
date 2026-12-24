
public class MergeSort {

    private static long jumlahPerbandingan = 0;

    public static long sort(int[] data) {

        jumlahPerbandingan = 0;

        if (data == null || data.length <= 1) {
            return jumlahPerbandingan;
        }

        int[] temp = new int[data.length];

        mergeSort(data, temp, 0, data.length - 1);

        return jumlahPerbandingan;
    }

    private static void mergeSort(
            int[] data, int[] temp, int kiri, int kanan) {

        if (kiri < kanan) {

            int tengah = kiri + (kanan - kiri) / 2;

            mergeSort(data, temp, kiri, tengah);

            mergeSort(data, temp, tengah + 1, kanan);

            merge(data, temp, kiri, tengah, kanan);
        }
    }

    private static void merge(
            int[] data, int[] temp,
            int kiri, int tengah, int kanan) {

        int i = kiri;
        int j = tengah + 1;
        int k = kiri;

        while (i <= tengah && j <= kanan) {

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

        while (i <= tengah) {
            temp[k] = data[i];
            i++;
            k++;
        }

        while (j <= kanan) {
            temp[k] = data[j];
            j++;
            k++;
        }

        for (int x = kiri; x <= kanan; x++) {
            data[x] = temp[x];
        }
    }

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
