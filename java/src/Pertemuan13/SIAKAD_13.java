package Pertemuan13;

import java.util.Scanner;

public class SIAKAD_13 {
    public static void main(String[] args) {
        Scanner Erik = new Scanner(System.in);
        
        System.out.println("Masukkan jumlah mahasiswa: ");
        int jmlmahasiswa = Erik.nextInt();

        System.out.println("Masukkan jumlah mata kuliah: ");
        int jmlMatkul = Erik.nextInt();

        int[][] nilai = new int [jmlmahasiswa][jmlMatkul];

        for (int i = 0; i < nilai.length; i++) {
            System.out.println("Input nilai mahasiswa ke-" + (i + 1));
            double totalPerSiswa = 0;

            for (int j = 0; j < nilai[i].length; j++) {
                System.out.print("Nilai mata kuliah " + (j + 1) + ": ");
                nilai[i][j] = Erik.nextInt();
                totalPerSiswa += nilai[i][j];
            }

        System.out.println("Nilai rata-rata: " + totalPerSiswa / nilai[i].length);
        }

        System.out.println("\n========================================");
        System.out.println("Rata-rata nilai setiap mata kuliah:");

        for (int j = 0; j < nilai[0].length; j++) {
            double totalPerMatkul = 0;

            for (int i = 0; i < nilai.length; i++) {
                totalPerMatkul += nilai[i][j];
            }

        System.out.println("Mata kuliah " + (j + 1) + ": " + totalPerMatkul / nilai.length);
        }
    }
}