
public class FibonacciSearch {

    private static long jumlahPerbandingan;

    public static int search(int[] data, int target) {

        jumlahPerbandingan = 0;

        int n = data.length;

        int fibM2 = 0;
        int fibM1 = 1;
        int fibM = fibM2 + fibM1;

        while (fibM < n) {
            fibM2 = fibM1;
            fibM1 = fibM;
            fibM = fibM2 + fibM1;
        }

        int offset = -1;

        while (fibM > 1) {

            int i = Math.min(offset + fibM2, n - 1);

            jumlahPerbandingan++;

            int hasil = Integer.compare(data[i], target);

            if (hasil < 0) {

                fibM = fibM1;
                fibM1 = fibM2;
                fibM2 = fibM - fibM1;

                offset = i;

            } else if (hasil > 0) {

                fibM = fibM2;
                fibM1 = fibM1 - fibM2;
                fibM2 = fibM - fibM1;

            } else {
                return i;
            }
        }

        if (fibM1 == 1 && offset + 1 < n) {

            jumlahPerbandingan++;

            if (data[offset + 1] == target) {
                return offset + 1;
            }
        }

        return -1;
    }

    public static long getJumlahPerbandingan() {
        return jumlahPerbandingan;
    }
}
