package Pertemuan15;

import java.util.Scanner;

public class RekapNilaiMahasiswa {
    public static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        return (0.35 * kuis) + (0.15 * uts) + (0.30 * uas) + (0.20 * rataTugas);
    }

    public static String tentukanStatus(double na) {
        if (na > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    public static double inputNilaiValid(Scanner input, String label) {
        double nilai;
        while (true) {
            System.out.print("Masukkan nilai " + label + " (0-100): ");
            nilai = input.nextDouble();
            if (nilai >= 0 && nilai <= 100) {
                return nilai;
            }
            System.out.println("Nilai tidak valid! Harus antara 0 - 100.");
        }
    }
    public static void main(String[] args) {
        Scanner Erik = new Scanner(System.in);
        int jmlMahasiswa = 0, jmlLulus = 0, jmlTidakLulus = 0;
        String ulang;

        do {
            jmlMahasiswa++;
            System.out.print("\nMasukkan nama mahasiswa: ");
            String nama = Erik.nextLine();

            double kuis = inputNilaiValid(Erik, "Kuis");
            double uts = inputNilaiValid(Erik, "UTS");
            double uas = inputNilaiValid(Erik, "UAS");

            double totalTugas = 0;
            for (int i = 1; i <= 5; i++) {
                totalTugas += inputNilaiValid(Erik, "Tugas ke-" + i);
            }

            double rataTugas = totalTugas / 5.0;
            double na = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            String status = tentukanStatus(na);

            System.out.printf("Hasil %s -> NA: %.2f | Status: %s\n", nama, na, status);

            if (status.equals("LULUS")) {
                jmlLulus++;
            } else {
                jmlTidakLulus++;
            }

            Erik.nextLine();
            System.out.print("Tambah mahasiswa? (y/t): ");
            ulang = Erik.nextLine();

        } while (ulang.equalsIgnoreCase("y"));

        System.out.println("\n=== Rekap Akhir Kelas ===");
        System.out.println("Jumlah Mahasiswa   : " + jmlMahasiswa);
        System.out.println("Jumlah Lulus       : " + jmlLulus);
        System.out.println("Jumlah Tidak Lulus : " + jmlTidakLulus);

        Erik.close();
    }
}