
public class LinearSearch {

    private static long jumlahPerbandingan;

    public static int search(int[] data, int target) {

        jumlahPerbandingan = 0;

        for (int i = 0; i < data.length; i++) {

            jumlahPerbandingan++;

            if (data[i] == target) {
                return i;
            }
        }

        return -1;
    }

    public static long getJumlahPerbandingan() {
        return jumlahPerbandingan;
    }
}
