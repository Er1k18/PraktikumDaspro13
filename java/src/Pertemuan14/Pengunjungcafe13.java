package Pertemuan14;

public class Pengunjungcafe13 {
    
    static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("Meja Nomor: " + nomorMeja);
        System.out.println("Daftar Nama Pengunjung:");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        daftarPengunjung(1, "Ali", "Budi", "Citra");
        daftarPengunjung(2, "Andi");
        daftarPengunjung(3, "Doni", "Eti", "Fahmi", "Galih");

    }
}
