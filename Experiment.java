
import java.util.Arrays;

public class Experiment {

    private static final int[] UKURAN_DATA = {
            100, 1000, 5000, 10000
    };

    private static final int PENGULANGAN = 5;
    private static final int PEMANASAN = 3;


    public static void jalankan(int[] dataUtama) {

        System.out.println("\n======================================");
        System.out.println("       HASIL EKSPERIMEN ALPRO");
        System.out.println("======================================");

        eksperimenSorting(dataUtama);
        eksperimenSearching(dataUtama);
    }


    private static void eksperimenSorting(int[] dataUtama) {

        System.out.println("\n========== EKSPERIMEN SORTING ==========");

        System.out.printf(
                "%-16s %-8s %-12s %-18s %-18s%n",
                "Algoritma", "Ukuran", "Kondisi",
                "Rata-rata (ns)", "Perbandingan"
        );

        for (int ukuran : UKURAN_DATA) {

            int[] dasar = Arrays.copyOf(dataUtama, ukuran);

            int[] random = dasar.clone();

            int[] ascending = dasar.clone();
            Arrays.sort(ascending);

            int[] descending = ascending.clone();
            balikArray(descending);

            ujiSorting("Merge Sort", random, "Random", true);
            ujiSorting("Insertion Sort", random, "Random", false);

            ujiSorting("Merge Sort", ascending, "Ascending", true);
            ujiSorting("Insertion Sort", ascending, "Ascending", false);

            ujiSorting("Merge Sort", descending, "Descending", true);
            ujiSorting("Insertion Sort", descending, "Descending", false);
        }
    }


    private static void ujiSorting(
            String nama,
            int[] sumber,
            String kondisi,
            boolean merge
    ) {


        for (int i = 0; i < PEMANASAN; i++) {

            int[] pemanasan = sumber.clone();

            if (merge) {
                MergeSort.sort(pemanasan);
            } else {
                InsertionSort.sort(pemanasan);
            }
        }

        long totalWaktu = 0;
        long totalPerbandingan = 0;

        for (int i = 0; i < PENGULANGAN; i++) {

            int[] data = sumber.clone();

            long start = System.nanoTime();

            long perbandingan;

            if (merge) {
                perbandingan = MergeSort.sort(data);
            } else {
                perbandingan = InsertionSort.sort(data);
            }

            long end = System.nanoTime();

            totalWaktu += (end - start);
            totalPerbandingan += perbandingan;
        }

        long rataWaktu = totalWaktu / PENGULANGAN;
        long rataPerbandingan = totalPerbandingan / PENGULANGAN;

        System.out.printf(
                "%-16s %-8d %-12s %-18d %-18d%n",
                nama, sumber.length, kondisi,
                rataWaktu, rataPerbandingan
        );
    }


    private static void eksperimenSearching(int[] dataUtama) {

        System.out.println("\n========== EKSPERIMEN SEARCHING ==========");

        System.out.printf(
                "%-18s %-8s %-15s %-18s %-18s%n",
                "Algoritma", "Ukuran", "Target",
                "Rata-rata (ns)", "Perbandingan"
        );

        for (int ukuran : UKURAN_DATA) {

            int[] data = Arrays.copyOf(dataUtama, ukuran);


            Arrays.sort(data);

            int[] target = {
                    data[0],
                    data[ukuran / 2],
                    data[ukuran - 1],
                    2000001
            };

            String[] posisi = {
                    "Awal",
                    "Tengah",
                    "Akhir",
                    "Tidak ditemukan"
            };

            for (int i = 0; i < target.length; i++) {

                ujiSearching(
                        "Linear Search",
                        data,
                        target[i],
                        posisi[i],
                        true
                );

                ujiSearching(
                        "Fibonacci Search",
                        data,
                        target[i],
                        posisi[i],
                        false
                );
            }
        }
    }

    // Pengujian satu algoritma searching
    private static void ujiSearching(
            String nama,
            int[] data,
            int target,
            String posisi,
            boolean linear
    ) {

        // Pemanasan JVM
        for (int i = 0; i < PEMANASAN; i++) {

            if (linear) {
                LinearSearch.search(data, target);
            } else {
                FibonacciSearch.search(data, target);
            }
        }

        long totalWaktu = 0;
        long totalPerbandingan = 0;

        for (int i = 0; i < PENGULANGAN; i++) {

            long start = System.nanoTime();

            if (linear) {
                LinearSearch.search(data, target);
            } else {
                FibonacciSearch.search(data, target);
            }

            long end = System.nanoTime();

            totalWaktu += (end - start);

            if (linear) {
                totalPerbandingan +=
                        LinearSearch.getJumlahPerbandingan();
            } else {
                totalPerbandingan +=
                        FibonacciSearch.getJumlahPerbandingan();
            }
        }

        long rataWaktu = totalWaktu / PENGULANGAN;
        long rataPerbandingan = totalPerbandingan / PENGULANGAN;

        System.out.printf(
                "%-18s %-8d %-15s %-18d %-18d%n",
                nama, data.length, posisi,
                rataWaktu, rataPerbandingan
        );
    }

    // Membalik array menjadi descending
    private static void balikArray(int[] data) {

        int kiri = 0;
        int kanan = data.length - 1;

        while (kiri < kanan) {

            int temp = data[kiri];

            data[kiri] = data[kanan];
            data[kanan] = temp;

            kiri++;
            kanan--;
        }
    }
}
