## 6.2.2 Verifikasi Hasil Percobaan
## input data
![alt text](image.png)
## Bubble Sort DSC
![alt text](image-1.png)
## Selection Sort ASC
![alt text](image-2.png)
## Insertion Sort ASC
![alt text](image-3.png)
## Pencarian Data
![alt text](image-4.png)

## 6.2.3 Pertanyaan
## 1. Jelaskan perbedaan metod tampilDataSearch dan tampilPosisi pada class MahasiswaBerprestasi! 
tampilPosisi → hanya menampilkan posisi/index data yang ditemukan. 
tampilDataSearch → menampilkan detail data mahasiswa (NIM, nama, kelas, IPK).
## 2. Jelaskan fungsi break pada kode program di bawah ini! 
```java
if (listMhs[j].ipk == cari) { 
    posisi = j; 
    break;
    }
```
break digunakan untuk menghentikan perulangan saat data sudah ditemukan, sehingga pencarian tidak dilanjutkan lagi.
## 3. Apa fungsi variabel pos atau indeks hasil pencarian dalam program sequential search? 
Variabel pos berfungsi untuk: Menyimpan letak/index data yang ditemukan dan Menjadi acuan untuk menampilkan data mahasiswa yang sesuai
## 4. Jika terdapat lebih dari satu data dengan nilai yang sama, hasil pencarian sequential search yang dibuat di atas akan menampilkan data ke berapa? Jelaskan.
Sequential search akan menampilkan data yang pertama ditemukan (index paling kecil), karena pencarian dilakukan dari awal dan langsung berhenti saat ketemu. 
## 5. Berkaitan dengan pertanyaan nomor 2 di atas, apa yang terjadi jika perintah break dihapus dari kode di atas?
Perulangan akan tetap berjalan sampai akhir, 
Nilai pos akan berisi index data terakhir yang sama, 
Jadi yang ditampilkan adalah data terakhir, bukan yang pertama

## 6.3.2 Verifikasi Hasil Percobaan
## Input Data
![alt text](image-5.png)
## Hasil inputan
![alt text](image-6.png)
## Hasil Pencarian
![alt text](image-7.png)

## 6.3.3 Pertanyaan
## 1.	Tunjukkan pada kode program yang mana proses divide dijalankan!
Divide (Membagi): Proses ini dijalankan pada baris kode:
```java
mid = (left + right) / 2;
```
Di sini, array "dibagi" secara konseptual dengan menentukan titik tengah untuk memperkecil ruang pencarian.
## 2.	Tunjukkan pada kode program yang mana proses conquer dijalankan!
Conquer (Menyelesaikan): Proses ini dijalankan saat fungsi memanggil dirinya sendiri (rekursif) dengan batasan baru:
```java
return findBinarySearch(cari, left, mid - 1);  //mencari di bagian kiri
// atau
return findBinarySearch(cari, mid + 1, right); //mencari di bagian kanan
```
## 3.	Apa fungsi left, right, dan mid?
left: Menunjukkan indeks paling awal (batas bawah) dari bagian array yang sedang diperiksa.
right: Menunjukkan indeks paling akhir (batas atas) dari bagian array yang sedang diperiksa.
mid: Menunjukkan indeks tengah. Digunakan sebagai acuan untuk membandingkan apakah nilai yang dicari sama dengan nilai di tengah, atau apakah pencarian harus berlanjut ke sisi kiri atau kanan.
## 4.	Jika data IPK yang dimasukkan tidak urut. Apakah program masih dapat berjalan? Mengapa demikian?
Program masih dapat berjalan (tidak error secara sistem), namun hasilnya akan salah atau tidak akurat. Binary Search bekerja berdasarkan asumsi bahwa data sudah terurut. Jika data acak, algoritma mungkin akan membuang setengah bagian array yang sebenarnya berisi data yang dicari karena mengira data tersebut berada di arah yang salah berdasarkan perbandingan dengan nilai mid.
## 5.	Jika IPK yang dimasukkan dari IPK terbesar ke terkecil (misal: 3.8, 3.7, 3.5, 3.4, 3.2) dan elemen yang dicari adalah 3.2. Bagaimana hasil dari binary search? Apakah sesuai? Jika tidak sesuai maka ubahlah kode program binary seach agar hasilnya sesuai
hasil akan tidak sesuai karena logika kode asli dibuat untuk data ascending (kecil ke besar).
Agar sesuai dengan data descending, logika perbandingannya harus dibalik 
```java
// Modifikasi logika untuk data Descending
if (listMhs[mid].ipk == cari) {
    return (mid);
} else if (listMhs[mid].ipk < cari) { // Ubah > menjadi <
    return findBinarySearch(cari, left, mid - 1);
} else {
    return findBinarySearch(cari, mid + 1, right);
}
```
## 6.	Jelaskan bagaimana binary search menentukan bahwa data yang dicari tidak ditemukan di dalam array.
Binary search menentukan data tidak ada melalui kondisi: 
```java
if (right >= left).
```
Setiap kali pencarian gagal di titik mid, rentang left dan right akan menyempit. Jika setelah terus dipersempit nilai left menjadi lebih besar dari right (left > right), itu berarti seluruh ruang pencarian telah habis diperiksa dan nilai tersebut memang tidak ada di dalam array. Maka, program akan keluar dari blok if dan menjalankan return -1;.
## 7.	Modifikasi program di atas yang mana jumlah mahasiswa yang diinputkan sesuai dengan masukan dari keyboard.
![alt text](image-8.png)