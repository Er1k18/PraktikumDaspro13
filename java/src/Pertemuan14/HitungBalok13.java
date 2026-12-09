package Pertemuan14;

import java.util.Scanner;

public class HitungBalok13 {
    static int hitungLuas(int pjg, int lb) {
        int Luas = pjg * lb;
        return Luas;
    }
    static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }
    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        int luasPermukaan = 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
        return luasPermukaan;
    }
    public static void main(String[] args) {
        Scanner Erik = new Scanner(System.in);
        int p, l, t, lp, vol;

        for (int i = 1; i <= 3; i++) {
            System.out.println("=== Balok ke-" + i + " ===");
            System.out.print("Masukkan panjang: ");
            p = Erik.nextInt();
            System.out.print("Masukkan lebar: ");
            l = Erik.nextInt();
            System.out.print("Masukkan tinggi: ");
            t = Erik.nextInt();

            lp = hitungLuasPermukaanBalok(p, l, t);
            vol = hitungVolume(t, p, l);

            System.out.println("Luas Permukaan Balok : " + lp);
            System.out.println("Volume Balok         : " + vol);
            System.out.println();

        }
        Erik.close();
    }
}