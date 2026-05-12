
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package jawabanuts.no1;
/**
 *
 * @author winar
 */
import java.util.Scanner;

public class JawabanUTSNO1 {
      /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        char ulang;

        do {

            System.out.print("Pilih Jenis Kelamin (L/P) : ");
            char jk = input.next().charAt(0);

            System.out.print("Masukkan Tinggi Badan : ");
            int tinggi = input.nextInt();

            int beratIdeal = 0;

            // Menentukan berat ideal
            if (jk == 'L' || jk == 'l') {
                beratIdeal = tinggi - 100;
            } else if (jk == 'P' || jk == 'p') {
                beratIdeal = tinggi - 110;
            }

            System.out.println("Berat Badan Ideal : " + beratIdeal + " Kg");

            System.out.print("Masukkan Berat Badan Anda : ");
            int berat = input.nextInt();

            int selisih = berat - beratIdeal;

            // Menentukan kategori
            if (berat <= beratIdeal) {
                System.out.println("Kategori : Kurus");
            } else {
                System.out.println("Kategori : Gemuk");
                System.out.println("Kurangi berat badan sebanyak "
                        + selisih + " Kg");
            }

            System.out.print("\nUlang Program? (Y/T) : ");
            ulang = input.next().charAt(0);

            System.out.println();

        } while (ulang == 'Y' || ulang == 'y');

        System.out.println("Program selesai.");
    }
}