# Pemrogaman2-25183207035-Studi-kasus2
tugas interface
Nama;Muhammad Akhsana Sabil
NIM; 25183207035
Kelas; 3A
cara pengerjaan; javac *.java
java Main
jawaban;
Interface Pembayaran berfungsi sebagai kontrak: semua metode pembayaran wajib punya method bayar(int jumlah). Dengan begitu Main cukup memakai tipe Pembayaran tanpa peduli jenisnya, dan metode baru (misalnya QRIS) mudah ditambahkan.
Jika Tunai tidak membuat method bayar, kompilasi gagal dengan error seperti "Tunai is not abstract and does not override abstract method bayar(int) in Pembayaran". Class yang mengimplementasikan interface wajib mengimplementasikan semua method-nya, kecuali class itu sendiri dibuat abstract.
<img width="611" height="293" alt="Screenshot 2026-12-18 061010" src="https://github.com/user-attachments/assets/a5828619-3406-41fe-822b-a5849c850d42" />
