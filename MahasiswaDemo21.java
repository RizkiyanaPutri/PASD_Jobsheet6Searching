import java.util.Scanner;

public class MahasiswaDemo21 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah mahasiswa: ");
        int jml = sc.nextInt();
        sc.nextLine();

        // Deklarasikan SEKALI saja dengan jumlah inputan
        MahasiswaBerprestasi21 list = new MahasiswaBerprestasi21(jml);

        System.out.println("Masukkan data mahasiswa");

        // Gunakan 'jml' sebagai batas perulangan
        for(int i = 0; i < jml; i++){ 
            System.out.println("Data mahasiswa ke-" + (i+1));

            System.out.print("NIM : ");
            String nim = sc.nextLine();

            System.out.print("Nama : ");
            String nama = sc.nextLine();

            System.out.print("Kelas : ");
            String kelas = sc.nextLine();

            System.out.print("IPK : ");
            double ipk = sc.nextDouble();
            sc.nextLine();

            Mahasiswa21 m = new Mahasiswa21(nim, nama, kelas, ipk);
            list.tambah(m);
            System.out.println();
        }

        // ... (proses sorting tetap sama)
        System.out.println("Data setelah Insertion Sort (Ascending)");
        list.insertionSort();
        list.tampil();

        System.out.println("-----------------------------------");
        System.out.print("Masukkan IPK mahasiswa yang dicari: ");
        double cari = sc.nextDouble();

        System.out.println("Menggunakan Sequential Search");
        int posisi = list.sequentialSearching(cari);
        list.tampilPosisi(cari, posisi);

        System.out.println("===================================");
        System.out.println("Menggunakan Binary Search");
        
        // Gunakan (jml - 1) sebagai indeks terakhir
        int posisiBinary = list.findBinarySearch(cari, 0, jml - 1);
        list.tampilPosisi(cari, posisiBinary);
        list.tampilDataSearch(cari, posisiBinary);
    }
}