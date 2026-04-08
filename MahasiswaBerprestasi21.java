public class MahasiswaBerprestasi21 {

    Mahasiswa21[] listMhs = new Mahasiswa21[5];
    int idx;

    // Tambahkan constructor ini utk modifikasi nomer 7
    MahasiswaBerprestasi21(int jumlah) {
        listMhs = new Mahasiswa21[jumlah];
    }

    void tambah(Mahasiswa21 m) {
        if (idx < listMhs.length) {
            listMhs[idx] = m;
            idx++;
        } else {
            System.out.println("Data sudah penuh");
        }
    }

    void tampil() {
        for (Mahasiswa21 m : listMhs) {
            if (m != null) {   // PERUBAHAN
                m.tampilInformasi();
            }
        }
    }

    void bubbleSort() {
        for (int i = 0; i < listMhs.length - 1; i++) {
            for (int j = 1; j < listMhs.length - i; j++) {
                if (listMhs[j].ipk > listMhs[j - 1].ipk) {
                    Mahasiswa21 tmp = listMhs[j];
                    listMhs[j] = listMhs[j - 1];
                    listMhs[j - 1] = tmp;
                }
            }
        }
    }

    void selectionSort() {
        for (int i = 0; i < listMhs.length - 1; i++) {
            int min = i;

            for (int j = i + 1; j < listMhs.length; j++) {
                if (listMhs[j].ipk < listMhs[min].ipk) {
                    min = j;
                }
            }

            Mahasiswa21 tmp = listMhs[min];
            listMhs[min] = listMhs[i];
            listMhs[i] = tmp;
        }
    }

    void insertionSort() {
        for (int i = 1; i < listMhs.length; i++) {
            Mahasiswa21 temp = listMhs[i];
            int j = i - 1;

            while (j >= 0 && listMhs[j].ipk > temp.ipk) {
                listMhs[j + 1] = listMhs[j];
                j--;
            }

            listMhs[j + 1] = temp;
        }
    }

            int sequentialSearching(double cari){
            int posisi = -1;

            for (int j = 0; j < listMhs.length; j++) {
                if (listMhs[j] != null && listMhs[j].ipk == cari) {
                    posisi = j;
                    break;
                }
            }

            return posisi;
    }

            void tampilPosisi(double x, int pos){
            if (pos != -1){
                System.out.println("Data mahasiswa dengan IPK " + x + " ditemukan pada indeks " + pos);
            } else {
                System.out.println("Data dengan IPK " + x + " tidak ditemukan");
            }
    }
            void tampilDataSearch(double x, int pos){
            if (pos != -1){
                System.out.println("NIM   : " + listMhs[pos].nim);
                System.out.println("Nama  : " + listMhs[pos].nama);
                System.out.println("Kelas : " + listMhs[pos].kelas);
                System.out.println("IPK   : " + x);
            } else {
                System.out.println("Data mahasiswa dengan IPK " + x + " tidak ditemukan");
            }
    }
            int findBinarySearch(double cari, int left, int right) {
                int mid;
                if (right >= left) {
                    mid = (left + right) / 2;
                    if (cari == listMhs[mid].ipk) {
                        return (mid);
                    } else if (listMhs[mid].ipk < cari) {
                        return findBinarySearch(cari, left, mid - 1);
                    } else {
                        return findBinarySearch(cari, mid + 1, right);
                    }
            }
            return -1;
    }
}