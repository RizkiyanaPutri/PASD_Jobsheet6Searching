## 6.2.2 Verifikasi Hasil Percobaan
## input data
![alt text](image.png)
## Bubble Sort ASC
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