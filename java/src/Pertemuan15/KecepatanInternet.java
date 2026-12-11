package Pertemuan15;

import java.util.Scanner;

public class KecepatanInternet {
    public static void main(String[] args) {
        Scanner Erik = new Scanner(System.in);

        double[] hasilUji = new double[5];
        double rataRata;
        int i = 0, jmlGagal = 0;
        String status;

        while (i < 5) {
            System.out.print("Masukkan hasil uji ke-" + (i + 1) + ": ");
            hasilUji[i] = Erik.nextDouble();

            if (hasilUji[i] > 0) {
            } else {
                jmlGagal += 1;
            }
            i = i + 1;
        }
        rataRata = hitungRataRata(hasilUji, jmlGagal);
        status = tentukanStatus(rataRata);

        System.out.println("\n--- Hasil Pengujian ---");
        System.out.println("Jumlah Gagal : " + jmlGagal);
        System.out.println("Rata-rata    : " + rataRata);
        System.out.println("Status       : " + status);

        Erik.close();
    }

    public static double hitungRataRata(double[] hasilUji, int jmlGagal) {
        double total = 0, rata = 0;
        int i = 0, jmlBerhasil;

        if (jmlGagal == 5) {
            rata = 0;
        } else {
            while (i < 5) {
                total = total + hasilUji[i];
                i = i + 1;
            }
            jmlBerhasil = 5 - jmlGagal;
            rata = total / jmlBerhasil;
        }

        return rata;
    }

    public static String tentukanStatus(double rataRata) {
        String status;

        if (rataRata >= 20) {
            status = "LAYAK";
        } else {
            status = "TIDAK LAYAK";
        }

        return status;
    }
}
