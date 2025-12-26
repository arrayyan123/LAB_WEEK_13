# LAB\_WEEK\_13 - MVVM, Repository, Room, & WorkManager for Data Persistence

**Link Google Drive**

[Keseluruhan Project](https://drive.google.com/drive/u/5/folders/1CgmF23CVRzYFQPoHMg_FHQT98gJ7RjwU)

[Images & Screenshots](https://drive.google.com/drive/u/5/folders/1p21juHSt-ve3JZ3Aa5ClJtzShRk2FHjd)

[APK File](https://drive.google.com/drive/u/5/folders/1P0yElvJYx45juPWBEyHZF5nflUVMOkR7)

## Commit History

  - **Commit No. 1** - Implementasi Data Binding (Mengganti *view lookup* manual dengan *layout binding* dan *Binding Adapter*).
  - **Commit No. 2** - Implementasi Room Database dan Pola Singleton untuk *caching* data.
  - **Commit No. 3** - Implementasi WorkManager untuk menjadwalkan *background refresh* data API.
  - **Commit No. 4** - Assignment (Menyelesaikan pertanyaan tugas arsitektur).

-----

## Fitur Aplikasi

Aplikasi daftar film ini diperbarui dari arsitektur Flow sebelumnya, dengan fokus pada ketahanan data, akses *offline*, dan pembaruan data yang efisien menggunakan Pola Arsitektur modern.

### **MVVM & Data Binding**

  - **Pemisahan Logika:** Menerapkan **MVVM (Model-View-ViewModel)** untuk memisahkan *business logic* dari UI, meningkatkan *testability* dan pemeliharaan kode.
  - **Komunikasi Langsung:** Menggunakan **Data Binding** untuk mengikat data dari ViewModel secara langsung ke komponen View, menghilangkan kebutuhan untuk menggunakan `findViewById`.

### **Repository Pattern & Data Caching (Room)**

  - **Single Source of Truth:** Menggunakan **Repository Pattern** untuk mengelola sumber data, menyinkronkan data antara API dan database lokal (Room).
  - **Akses *Offline***: Data film disimpan secara lokal di **Room Database** (sebagai *cache*), memungkinkan pengguna mengakses data meskipun tidak ada koneksi internet.
  - **Pola Singleton:** Database diimplementasikan menggunakan **Pola Singleton** untuk memastikan hanya satu *instance* database yang berjalan di seluruh aplikasi, menjamin integritas data dan efisiensi.

### **WorkManager & Background Refresh**

  - **Pembaruan Berkala:** Menggunakan **WorkManager** untuk menjadwalkan tugas *background* (`MovieWorker`) secara periodik (misalnya, setiap 1 jam).
  - **Kondisi Tugas:** Tugas diatur dengan *constraints* agar hanya berjalan ketika perangkat **terhubung ke internet** (`NetworkType.CONNECTED`).
  - **Data Tetap Segar:** WorkManager berfungsi untuk mengambil data terbaru dari API dan menyimpannya kembali ke database Room, memastikan data *cache* selalu *up-to-date*.

-----

## Teknologi yang Digunakan

### **Android Architecture Components**

  - **ViewModel** - *Data holder* yang *lifecycle-aware*.
  - **Data Binding** - Pustaka untuk menghubungkan View dan data.
  - **Room** - Pustaka ORM untuk *persistence storage* dan *caching*.
  - **Repository Pattern** - Pola untuk mengelola *multiple data sources*.
  - **WorkManager** - Pustaka untuk menjadwalkan tugas *background* yang terstruktur dan tahan lama (*resilient*).

### **Kotlin Components**

  - **Kotlin Coroutines & Flow** - Digunakan untuk operasi *asynchronous* yang aman di lapisan Repository dan Worker.

### **Networking & Data Processing**

  - **Retrofit** - HTTP client untuk komunikasi API.
  - **Gson Converter** - Digunakan oleh Retrofit untuk konversi JSON.
  - **Glide** - Pustaka untuk memuat dan *caching* gambar.

### **UI Components**

  - **Activity** - `MainActivity` dan `DetailsActivity`.
  - **RecyclerView** - Menampilkan daftar film.

-----

## Architecture Benefits

### **Modern Concurrency**

  - **Structured Concurrency:** Coroutines memastikan operasi *network* dan *database* berjalan dengan aman di *background thread* dan secara otomatis dibatalkan ketika ViewModel dihancurkan.

### **Data Persistence & Resilience**

  - **Data Consistency:** Pola Repository menjamin sinkronisasi data yang teratur dan Pola Singleton menjamin integritas *instance* database.
  - **Akses Offline:** Penggunaan Room secara langsung memberikan fitur ketersediaan data, meningkatkan pengalaman pengguna.

### **Improved Maintainability**

  - **Clear Responsibility:** Pemisahan tugas yang bersih (MVVM) dan *Data Binding* membuat Activity menjadi lebih ramping dan logis, sehingga kode menjadi lebih mudah diuji dan dikelola.
  - **Efisiensi Sumber Daya:** WorkManager memastikan tugas *refresh* data hanya berjalan ketika kondisi yang diperlukan terpenuhi (misalnya, adanya koneksi internet), mengoptimalkan penggunaan baterai dan *bandwidth*.
