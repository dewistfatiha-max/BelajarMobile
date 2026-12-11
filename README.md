# BelajarMobile — Proyek Kartu Profil

Aplikasi Android (`com.example.belajarmobile`) yang dikembangkan menggunakan Kotlin, XML layout, Android Studio, dan Gradle[cite: 6, 10]. Pada pengembangan proyek ini terdapat fitur profil, penyimpanan data lokal dengan `SharedPreferences` dan database `Room` (`Catatan`), pengambilan data dari internet menggunakan `Retrofit` dan `RecyclerView`, serta fitur perangkat di `DeviceFeatureActivity` (kamera, lokasi didapatkan, dan notifikasi)[cite: 10].

## Struktur Komponen Utama (`com.example.belajarmobile`)
- **Profil & Navigasi**: `MainActivity` dan `SecondActivity`[cite: 10].
- **Database Lokal (`Room`)**: `AppDatabase`, `Catatan`, `CatatanDao`, `CatatanActivity`, dan `CatatanAdapter`[cite: 10].
- **Jaringan & Daftar Data (`Retrofit` + `RecyclerView`)**: `ApiService`, `RetrofitClient`, `User`, `UserAdapter`, `UserListActivity`, `Quote.kt`, `QuoteAdapter`, dan `QuoteListActivity`[cite: 10].
- **Fitur Perangkat**: `DeviceFeatureActivity` (mencakup fitur kamera, fitur lokasi didapatkan, dan fitur notifikasi)[cite: 10].
- **Konfigurasi & Resource**: `AndroidManifest.xml`, `build.gradle`, `proguard-rules.pro`, dan folder `res`[cite: 10].

## Fitur Perangkat (`DeviceFeatureActivity`)
- **Fitur Kamera**: Mengakses kamera perangkat untuk mengambil gambar (`03-fitur-kamera-digunakan.jpeg`)[cite: 10].
- **Fitur Lokasi Didapatkan**: Mengambil dan menampilkan informasi lokasi perangkat (`04-fitur-lokasi-didapatkan.jpeg`)[cite: 10].
- **Fitur Notifikasi**: Menampilkan notifikasi pada perangkat (`05-Fitur-notifikasi-didapatkan.jpeg`)[cite: 10].

## Dokumentasi File Gambar (`dokumentasi-apk`)
- `01-fitur-perangkat.jpeg`[cite: 10]
- `02-buka-fitur-perangkat.jpeg`[cite: 10]
- `03-fitur-kamera-digunakan.jpeg`[cite: 10]
- `04-fitur-lokasi-didapatkan.jpeg`[cite: 10]
- `05-Fitur-notifikasi-didapatkan.jpeg`[cite: 10]

## Cara Menjalankan Aplikasi
1. Buka folder proyek (`proyek-kartu-profil-p4-p6`) di **Android Studio**[cite: 4, 6].
2. Tunggu proses *Gradle sync* selesai[cite: 4].
3. Hubungkan perangkat Android atau jalankan emulator, lalu klik **Run** di Android Studio[cite: 4].
