# Portofolio Web Spring Boot

Aplikasi portofolio pribadi berbasis Spring Boot dan Thymeleaf, dilengkapi REST API dan pengujian endpoint menggunakan HTTPie.

## Persyaratan
- Java 17 atau lebih baru (diuji dengan Java 25 / 21)
- HTTPie (untuk pengujian endpoint)

## Cara Menjalankan Aplikasi
1. Buka terminal di dalam folder proyek (yang berisi `pom.xml`).
2. Jalankan perintah berikut:
   ```bash
   .\mvnw.cmd spring-boot:run
```
3. Buka browser dan kunjungi: `http://localhost:8080/`

## Daftar Endpoint
- `GET /` — Halaman HTML portofolio
- `GET /api/profile` — Data profil
- `GET /api/skills` — Daftar keahlian
- `GET /api/projects` — Daftar proyek
- `GET /api/projects/{id}` — Detail satu proyek
- `POST /api/projects` — Menambah proyek
- `PUT /api/projects/{id}` — Mengubah proyek
- `DELETE /api/projects/{id}` — Menghapus proyek
- `POST /api/contact` — Mengirim pesan kontak