
import java.util.Random;

public class DataGenerator {

    public static int[] generateData() {

        int studiKasus = 4;

        int jumlahData = 10000;

        Random rand = new Random(42);

        int[] data = new int[jumlahData];

        String namaKasus = "";
        String atribut = "";

        int nilaiMinimum = 0;
        int nilaiMaksimum = 0;

        switch (studiKasus) {

            case 4:
                namaKasus = "Tiket Transportasi";
                atribut = "Harga Tiket";
                nilaiMinimum = 50000;
                nilaiMaksimum = 2000000;
                break;

            default:
                System.out.println("Studi kasus tidak valid.");
                return new int[0];
        }


        for (int i = 0; i < jumlahData; i++) {

            data[i] = nilaiMinimum
                    + rand.nextInt(
                    nilaiMaksimum - nilaiMinimum + 1);
        }


        System.out.println("STUDI KASUS: " + namaKasus);
        System.out.println("Atribut: " + atribut);
        System.out.println("Jumlah data: " + jumlahData);

        System.out.println("\n20 data pertama:");

        for (int i = 0; i < 20; i++) {
            System.out.print(data[i] + " ");
        }


        int min = data[0];
        int max = data[0];

        for (int i = 1; i < jumlahData; i++) {

            if (data[i] < min) {
                min = data[i];
            }

            if (data[i] > max) {
                max = data[i];
            }
        }

        System.out.println("\nNilai minimum: " + min);
        System.out.println("Nilai maksimum: " + max);

        return data;
    }

    public static void main(String[] args) {
        generateData();
    }
}
