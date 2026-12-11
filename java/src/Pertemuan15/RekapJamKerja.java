package Pertemuan15;

import java.util.Scanner;

public class RekapJamKerja {
    public static int cariJamTerbanyak(int[] jamPegawai) {
        int max = jamPegawai[0];
        int j = 1;
        while (j < 5) {
            if (jamPegawai[j] > max) {
                max = jamPegawai[j];
            }
            j = j + 1;
        }
        return max;
    }

    public static String tentukanStatusLembur(int totalJam) {
        String status;
        if (totalJam > 40) {
            status = "LEMBUR";
        } else {
            status = "TIDAK LEMBUR";
        }
        return status;
    }
    public static void main(String[] args) {
        Scanner Erik = new Scanner(System.in);

        int JmlPegawai, i, j, jam, totalJam, jamMax, totalHari, maxHari, hariMax;
        String status;

        System.out.print("Masukkan jumlah pegawai: ");
        JmlPegawai = Erik.nextInt();

        String[] nama = new String[JmlPegawai];
        int[][] jamKerja = new int[JmlPegawai][5];

        i = 0;
        while (i < JmlPegawai) {
            System.out.print("Masukkan nama pegawai ke-" + (i + 1) + ": ");
            nama[i] = Erik.next();

            j = 0;
            while (j < 5) {
                System.out.print("Masukkan jam kerja hari ke-" + (j + 1) + ": ");
                jam = Erik.nextInt();

                if (jam >= 0 && jam <= 12) {
                    jamKerja[i][j] = jam;
                    j = j + 1;
                } else {
                    System.out.println("Jam tidak valid");
                }
            }
            i = i + 1;
        }

        System.out.println("\n--- Rekap Per Pegawai ---");
        i = 0;
        while (i < JmlPegawai) {
            totalJam = 0;
            j = 0;
            while (j < 5) {
                totalJam += jamKerja[i][j];
                j = j + 1;
            }

            jamMax = cariJamTerbanyak(jamKerja[i]);
            status = tentukanStatusLembur(totalJam);

            System.out.println("Nama: " + nama[i] + " | Total Jam: " + totalJam + 
                               " | Jam Max: " + jamMax + " | Status: " + status);
            i = i + 1;
        }

        System.out.println("\n--- Rekap Per Hari ---");
        maxHari = -1;
        hariMax = -1;
        j = 0;
        while (j < 5) {
            totalHari = 0;
            i = 0;
            while (i < JmlPegawai) {
                totalHari += jamKerja[i][j];
                i = i + 1;
            }

            System.out.println("Hari " + (j + 1) + ": " + totalHari);

            if (totalHari > maxHari) {
                maxHari = totalHari;
                hariMax = j + 1;
            }
            j = j + 1;
        }

        System.out.println("Hari dengan total jam kerja tertinggi: Hari ke-" + hariMax);
        Erik.close();
    }
}
