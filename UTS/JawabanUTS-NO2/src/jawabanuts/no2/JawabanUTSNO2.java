

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package jawabanuts.no2;
    /**
 *
 * @author winar
 */
import java.util.Scanner;

public class JawabanUTSNO2 {
        /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        char ulang;

        do {

            System.out.print("Masukkan Jumlah Mahasiswa : ");
            int jumlah = input.nextInt();
            input.nextLine();

            System.out.println("\nDAFTAR NILAI MAHASISWA");

            for (int i = 1; i <= jumlah; i++) {

                System.out.println("\nMahasiswa Ke-" + i);

                System.out.print("Nama : ");
                String nama = input.nextLine();

                System.out.print("Nilai Tugas : ");
                double tugas = input.nextDouble();

                System.out.print("Nilai UTS : ");
                double uts = input.nextDouble();

                System.out.print("Nilai UAS : ");
                double uas = input.nextDouble();
                input.nextLine();

                // Hitung nilai akhir
                double akhir = (tugas * 0.3)
                             + (uts * 0.3)
                             + (uas * 0.4);

                char grade;

                // Menentukan grade
                if (akhir >= 80) {
                    grade = 'A';
                } else if (akhir >= 70) {
                    grade = 'B';
                } else if (akhir >= 59) {
                    grade = 'C';
                } else if (akhir >= 50) {
                    grade = 'D';
                } else {
                    grade = 'E';
                }

                // Output
                System.out.println("Nama        : " + nama);
                System.out.println("Nilai Akhir : " + akhir);
                System.out.println("Grade       : " + grade);
            }

            System.out.print("\nUlang Program? (Y/T) : ");
            ulang = input.next().charAt(0);
            input.nextLine();

            System.out.println();

        } while (ulang == 'Y' || ulang == 'y');

        System.out.println("Program selesai.");
    }
}