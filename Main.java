import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Membuat dataset utama
        int[] data = DataGenerator.generateData();

        int pilihan;

        do {

            System.out.println("\n======================================");
            System.out.println("       PROGRAM TIKET TRANSPORTASI");
            System.out.println("           TUGAS BESAR ALPRO");
            System.out.println("======================================");

            System.out.println("1. Tampilkan Data Tiket");
            System.out.println("2. Sorting dengan Merge Sort");
            System.out.println("3. Sorting dengan Insertion Sort");
            System.out.println("4. Searching dengan Linear Search");
            System.out.println("5. Searching dengan Fibonacci Search");
            System.out.println("6. Eksperimen dan Perbandingan Algoritma");
            System.out.println("0. Keluar");

            System.out.print("\nPilih menu: ");
            pilihan = input.nextInt();

            switch (pilihan) {

                case 1:

                    tampilkanData(data);
                    break;

                case 2:

                    jalankanMergeSort(data);
                    break;

                case 3:

                    jalankanInsertionSort(data);
                    break;

                case 4:

                    System.out.print("Masukkan harga tiket yang dicari: ");
                    int targetLinear = input.nextInt();

                    long startLinear = System.nanoTime();
                    int indeksLinear = LinearSearch.search(
                            data, targetLinear
                    );
                    long endLinear = System.nanoTime();

                    tampilkanHasilSearch(
                            indeksLinear,
                            LinearSearch.getJumlahPerbandingan(),
                            endLinear - startLinear
                    );

                    break;

                case 5:

                    int[] dataTerurut = data.clone();
                    Arrays.sort(dataTerurut);

                    System.out.print("Masukkan harga tiket yang dicari: ");
                    int targetFib = input.nextInt();

                    long startFib = System.nanoTime();
                    int indeksFib = FibonacciSearch.search(
                            dataTerurut, targetFib
                    );
                    long endFib = System.nanoTime();

                    tampilkanHasilSearch(
                            indeksFib,
                            FibonacciSearch.getJumlahPerbandingan(),
                            endFib - startFib
                    );

                    break;

                case 6:

                    Experiment.jalankan(data);
                    break;

                case 0:

                    System.out.println("Program selesai. Terima kasih!");
                    break;

                default:

                    System.out.println("Pilihan tidak valid!");
            }

        } while (pilihan != 0);

        input.close();
    }

    // Menampilkan sebagian data
    private static void tampilkanData(int[] data) {

        System.out.println("\n20 data pertama:");

        for (int i = 0; i < 20 && i < data.length; i++) {
            System.out.print(data[i] + " ");
        }

        System.out.println("\nJumlah data: " + data.length);
    }

    // Menjalankan Merge Sort
    private static void jalankanMergeSort(int[] data) {

        int[] salinan = data.clone();

        System.out.println("\nMERGE SORT");

        System.out.println("Data sebelum sorting:");
        tampilkanSebagian(salinan);

        long start = System.nanoTime();

        long perbandingan = MergeSort.sort(salinan);

        long end = System.nanoTime();

        System.out.println("\nData setelah sorting:");
        tampilkanSebagian(salinan);

        System.out.println("\nJumlah perbandingan: " + perbandingan);
        System.out.println("Waktu eksekusi: " + (end - start) + " ns");
    }

    // Menjalankan Insertion Sort
    private static void jalankanInsertionSort(int[] data) {

        int[] salinan = data.clone();

        System.out.println("\nINSERTION SORT");

        System.out.println("Data sebelum sorting:");
        tampilkanSebagian(salinan);

        long start = System.nanoTime();

        long perbandingan = InsertionSort.sort(salinan);

        long end = System.nanoTime();

        System.out.println("\nData setelah sorting:");
        tampilkanSebagian(salinan);

        System.out.println("\nJumlah perbandingan: " + perbandingan);
        System.out.println("Waktu eksekusi: " + (end - start) + " ns");
    }

    // Menampilkan hasil pencarian
    private static void tampilkanHasilSearch(
            int indeks, long perbandingan, long waktuEksekusi) {

        if (indeks != -1) {

            System.out.println("Harga tiket ditemukan!");
            System.out.println("Indeks: " + indeks);

        } else {

            System.out.println("Harga tiket tidak ditemukan.");
        }

        System.out.println("Jumlah perbandingan: " + perbandingan);
        System.out.println("Waktu eksekusi: " + waktuEksekusi + " ns");
    }

    // Menampilkan sebagian array
    private static void tampilkanSebagian(int[] data) {

        int batas = Math.min(data.length, 20);

        for (int i = 0; i < batas; i++) {
            System.out.print(data[i] + " ");
        }

        if (data.length > batas) {
            System.out.print("...");
        }

        System.out.println();
    }
}