package Pertemuan13;

import java.util.Scanner;

public class Tugas1_13 {
    public static void main(String[] args) {
        Scanner Erik = new Scanner(System.in);

        int jmlResponden = 10;
        int jmlPertanyaan = 6;
        int[][] survei = new int[jmlResponden][jmlPertanyaan];

        for (int i = 0; i < survei.length; i++) {
            System.out.println("\n=== Input Data Responden ke-" + (i + 1) + " ===");
            for (int j = 0; j < survei[i].length; j++) {
                int skor;
                do {
                    System.out.print("Jawaban Pertanyaan " + (j + 1) + " (1-5): ");
                    skor = Erik.nextInt();
                    if (skor < 1 || skor > 5) {
                        System.out.println("Input tidak valid! Masukkan angka 1 sampai 5.");
                    }
                } while (skor < 1 || skor > 5);

                survei[i][j] = skor;
            }
        }

        System.out.println("\n==========================================");
        System.out.println("Rata-rata Nilai Setiap Responden:");
        for (int i = 0; i < survei.length; i++) {
            double totalResponden = 0;
            for (int j = 0; j < survei[i].length; j++) {
                totalResponden += survei[i][j];
            }
            double rataResponden = totalResponden / survei[i].length;
            System.out.printf("Responden ke-%d : %.2f%n", (i + 1), rataResponden);
        }

        System.out.println("\n==========================================");
        System.out.println("Rata-rata Nilai Setiap Pertanyaan:");
        for (int j = 0; j < survei[0].length; j++) {
            double totalPertanyaan = 0;
            for (int i = 0; i < survei.length; i++) {
                totalPertanyaan += survei[i][j];
            }
            double rataPertanyaan = totalPertanyaan / survei.length;
            System.out.printf("Pertanyaan %d    : %.2f%n", (j + 1), rataPertanyaan);
        }

        double totalKeseluruhan = 0;
        for (int i = 0; i < survei.length; i++) {
            for (int j = 0; j < survei[i].length; j++) {
                totalKeseluruhan += survei[i][j];
            }
        }
        double rataKeseluruhan = totalKeseluruhan / (jmlResponden * jmlPertanyaan);

        System.out.println("\n==========================================");
        System.out.printf("Rata-rata Keseluruhan : %.2f%n", rataKeseluruhan);
        System.out.println("==========================================");

        Erik.close();
    }
}