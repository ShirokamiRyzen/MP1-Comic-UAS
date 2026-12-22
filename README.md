# Comic MP1 — Aplikasi Katalog Komik

Proyek **Ujian Akhir Semester (UAS) Ganjil Tahun Akademik 2026/2027** untuk mata kuliah **Mobile Programming I (IF23251)**.

| Informasi | Keterangan |
| :--- | :--- |
| **Mata Kuliah / Kode / SKS** | Mobile Programming I / IF23251 / 3 SKS |
| **Program Studi** | Teknik Informatika |
| **Institusi** | STT. Wastukancana Purwakarta |
| **Dosen Pengampu** | Meriska Defriani, S.Kom, M.Kom |
| **Sifat Ujian** | Project Take Home |
| **Tema Aplikasi** | Katalog Komik |

## Anggota Kelompok

| Nama | NIM |
| :--- | :--- |
| **Fatih Firdaus** | `241351132` |
| **Fadjar Buwana** | `241351130` |

---

## Fitur Utama & Pemenuhan Ketentuan UAS

1. **Custom Splash Screen (`SplashActivity`)**
   - Menggunakan nama Activity yang mengandung kata `Splash` (`SplashActivity`) sebagai entry point aplikasi di `AndroidManifest.xml`.
   - Menampilkan logo aplikasi, judul, subjudul, animasi masuk halus, serta transisi otomatis ke halaman utama.

2. **Halaman Utama (`MainActivity`)**
   - Menampilkan **12 judul komik populer** (campuran Manga, Manhwa, dan Manhua) menggunakan `RecyclerView` dan `MaterialCardView` (`CardView`).
   - Setiap item menampilkan sampul komik, judul, kategori, status (`Ongoing` / `Tamat`), jumlah chapter, genre, dan ringkasan singkat.
   - Mendukung click handler pada setiap item untuk membuka halaman detail komik yang dipilih.

3. **Halaman Detail (`DetailActivity`)**
   - Seluruh konten dibungkus dalam `ScrollView` sehingga tetap terbaca rapi baik dalam orientasi **portrait** maupun **landscape**.
   - Menampilkan gambar sampul dan judul yang selaras dengan daftar utama, judul Indonesia, badge status, metadata lengkap (penulis/kreator, genre/konsep, total chapter, rating usia, sumber data), serta sinopsis lengkap.
   - Mengimplementasikan fungsi **Share** menggunakan tombol dengan ID `action_share` (`Intent.ACTION_SEND` + `Intent.createChooser`).

4. **Halaman About (`AboutActivity`)**
   - Dapat diakses dari toolbar halaman utama melalui item menu dengan ID `about_page`.
   - Menampilkan informasi aplikasi dan daftar anggota kelompok lengkap beserta foto, nama, dan NIM.

5. **Desain Modern Material 3 (Light & Dark Mode)**
   - Menggunakan Material Components for Android (`1.14.0`) dengan palet tonal Material 3 (`colorPrimaryContainer`, `colorSecondaryContainer`, `colorSurfaceContainerLow`, `ShapeableImageView`, `MaterialDivider`, dan `AppBarLayout` `liftOnScroll`) yang mendukung mode terang maupun mode gelap.

---

## Sumber Data & Aset

Data 12 komik populer beserta gambar sampul diambil dari API Komiku ([stream.debian.web.id/docs#tag/komiku](https://stream.debian.web.id/docs#tag/komiku)) dan disimpan secara lokal di dalam proyek (`ComicData.kt` dan `app/src/main/res/drawable/cover_komiku_*.webp|.jpg`) agar aplikasi dapat berjalan cepat dan tetap tampil penuh tanpa bergantung pada koneksi internet saat runtime.

---

## Teknologi yang Digunakan

- **Bahasa**: Kotlin
- **UI Toolkit**: XML + ViewBinding + Material Components (`1.14.0`, Material 3)
- **Komponen Utama**: `RecyclerView`, `MaterialCardView`, `ScrollView`, `CoordinatorLayout`, `AppBarLayout`, `MaterialToolbar`, `ShapeableImageView`, `MaterialButton`
- **Testing**: JUnit 4 (`ComicDataTest.kt`)

---

## Struktur Proyek

```text
app/src/main/
├── java/com/latihan/comicmp1/
│   ├── adapter/ComicAdapter.kt
│   ├── data/
│   │   ├── AboutData.kt
│   │   └── ComicData.kt
│   ├── model/
│   │   ├── Comic.kt
│   │   └── TeamMember.kt
│   ├── AboutActivity.kt
│   ├── DetailActivity.kt
│   ├── MainActivity.kt
│   └── SplashActivity.kt
└── res/
    ├── drawable/          # Ikon UI & 12 aset sampul komik Komiku
    ├── layout/            # activity_splash, activity_main, item_comic, activity_detail, activity_about, item_member
    ├── menu/              # menu_main.xml (id: about_page)
    ├── values/            # colors.xml, themes.xml, strings.xml, dimens.xml
    └── values-night/      # colors.xml, themes.xml (dukungan Dark Mode)
```

---

## Cara Menjalankan Proyek

1. Buka folder proyek `ComicMP1` di **Android Studio**, tunggu proses Gradle Sync selesai, lalu jalankan ke Emulator atau perangkat Android (`Run 'app'`).
2. Atau melalui terminal (PowerShell) untuk membangun APK debug dan menjalankan unit test:

```powershell
.\gradlew.bat assembleDebug testDebugUnitTest
```
