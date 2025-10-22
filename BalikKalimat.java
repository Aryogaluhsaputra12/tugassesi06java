import java.util.Scanner;

public class BalikKalimat {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan kalimat: ");
        String kalimat = input.nextLine();

        String hasilBalik = "";
        for (int i = kalimat.length() - 1; i >= 0; i--) {
            hasilBalik += kalimat.charAt(i);
        }

        System.out.println("Hasil dibalik: " + hasilBalik);
        System.out.println("Jumlah karakter: " + kalimat.length());

        input.close();
    }
}
