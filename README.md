<h1 align="center">TixNow</h1>

![Mockup](/materials/img/mockup.png)

## Introduction

TixNow adalah sistem pemesanan tiket bioskop end-to-end yang memungkinkan pengguna melihat film yang sedang/akan tayang, mengecek jadwal per tanggal dan studio, memilih kursi secara interaktif, lalu membuat pemesanan dan mendapatkan tiket digital.

---

## **`Kelompok 7:`**

- **Fatihah Nur Amalia Purnomo**
- **Hanifa Salsabila**
- **Muhammad Raditya Haikal mumtaz**
- **Arvi Rizqi Fadhila**
- _Devin Arjuna Christyantino (inactive)_

---

## **`Design & Documentation:`**

- [Slide of Presentation](https://www.canva.com/design/DAG3u-aDqFI/I4EXx6YDBsUtojB6AFdEEQ/edit?utm_content=DAG3u-aDqFI&utm_campaign=designshare&utm_medium=link2&utm_source=sharebutton)
- [ERD](/materials/ticket_erd.png)
- [BPMN](/materials/bpmn.jpg)
- [Figma](https://www.figma.com/proto/ZXAeYeKcu4mk2qwAEoA8Ml/TixNow?node-id=6-12&t=XKdU27nikR473Fbu-1&scaling=min-zoom&content-scaling=fixed&page-id=0%3A1&starting-point-node-id=6%3A12)
- [Progress of Project](https://docs.google.com/spreadsheets/d/1D1iJxd9eUz-Rxc-xeHk6zV8JVaBlLiQ4F5NBKOkv2FU/edit?gid=0#gid=0)
- [Data Dummy](https://docs.google.com/spreadsheets/d/1anZm2pw-rV6vx8V9sagDQBcs3lORX7-V5ZcqIClv_go/edit?gid=755203958#gid=755203958)
- [Data Insert](/materials/cinema_dummy.sql)

---

# `🖥️ TixNow — ClientApp (Frontend)`

---

## 📖 Ringkasan Fitur

- **Publik**
  - Home: daftar film, chip filter.
  - Detail Film: jadwal tayang per tanggal, studio & slot jam.
  - Seats: peta kursi per jadwal, pilih kursi, hitung total.
  - Checkout/Receipt: membuat booking dan menampilkan tiket.
  - Tickets: daftar tiket milik user yang login.
  - Auth: Login & Register (session-based).
- **Admin Dashboard**
  - Section **Bookings** (utama), **Movies**, **Showtimes**, **Studios** (Seats/Users placeholder).
  - _Partial loader_ via `GET /dashboard/{section}/content`, data disiapkan di `DashboardPageController`.
  - Tabel bookings menggunakan kolom (key) berikut:  
    `bookingId`, `code`, `title`, `studioName`, `scheduleDate`, `scheduleTime`, `seatCodes`, `total`.

---

## 🧑‍💻 Tech Stack

- Java 17, Spring Boot 3.5.x
- Thymeleaf + Thymeleaf Layout Dialect
- Bootstrap 5.3 + Bootstrap Icons
- DevTools (live reload)
- RestClient (Spring) untuk memanggil API backend

---

## ⚙️ Konfigurasi

Direktori: `src/main/resources/application.yaml`

```yaml
spring:
  thymeleaf:
    cache: false
server:
  port: 8081

backend:
  api:
    base-url: http://localhost:8080
```

- `server.port`: port ClientApp (default `8081`).
- `backend.api.base-url`: base URL **serverapp**. Sesuaikan kalau backend berjalan di host/port lain.

---

## 🚀 Quick Start
```bash
# Jalankan backend serverapp terlebih dahulu (port 8080 by default)

# Jalankan ClientApp (port 8081)
mvn spring-boot:run
```

Build JAR:

```bash
mvn clean package
mvn spring-boot:run
# atau
java -jar target/clientApp-0.0.1-SNAPSHOT.jar
```

---

## 📂 Struktur Direktori Utama

```
src/main/java/com/tixnow/clientApp
├─ config/
├─ controller/
├─ dto/
│  └─ auth/
├─ services/
└─ ClientAppApplication.java

src/main/resources/
├─ static/
│  ├─ css/
│  ├─ js/
│  └─ img/
└─ templates/
   ├─ components/
   ├─ dashboard/
   ├─ views/
   ├─ index.html
   ├─ index-dashboard.html
   └─ index-auth.html
```

---

## 📚 Routes

- Publik
  - `/` → `views/home.html`
  - `/movie/{id}` → detail film
  - `/movie/{movieId}/seats?scheduleId=...` → pemilihan kursi
  - `/receipt/{bookingId}` → tiket/struk
  - `/login`, `/register`
- Admin
  - `/dashboard` → kerangka layout admin (`index-dashboard.html`) dan _default_ section **bookings**.
  - `/dashboard/{section}/content` → memuat konten dinamis (fragment) untuk: `bookings|movies|showtimes|studios`.

---

## 🎨 Styling

- **Bootstrap 5.3** dan **Bootstrap Icons** dari CDN.
- CSS lokal:
  - `static/css/app.css` — style umum clientapp.
  - `static/css/tokens.css` — token warna/variabel.
  - `static/css/admin.css` — style halaman dashboard admin.

---

## 📷 Screenshot

- [Slide of Presentation](https://www.canva.com/design/DAG3u-aDqFI/I4EXx6YDBsUtojB6AFdEEQ/edit?utm_content=DAG3u-aDqFI&utm_campaign=designshare&utm_medium=link2&utm_source=sharebutton)
- [BPMN - Draw IO](https://drive.google.com/drive/folders/1Am_voXcXuYSaSZugbofI166zIcKEGB19?usp=sharing)
- [Entity Relational Diagram - Draw IO](https://drive.google.com/drive/folders/1Am_voXcXuYSaSZugbofI166zIcKEGB19?usp=sharing)
- [Data Dummy - Google Sheet](#)
- [Progress of Project - Google Sheet](https://docs.google.com/spreadsheets/d/1D1iJxd9eUz-Rxc-xeHk6zV8JVaBlLiQ4F5NBKOkv2FU/edit?usp=sharing)
- [Figma](https://www.figma.com/proto/ZXAeYeKcu4mk2qwAEoA8Ml/TixNow?node-id=6-12&t=XKdU27nikR473Fbu-1&scaling=min-zoom&content-scaling=fixed&page-id=0%3A1&starting-point-node-id=6%3A12)


---

## 🚀 Quick Start

1. Jalankan backend Spring Boot di `http://localhost:8080`.
2. Import **Postman collection** di atas.
3. Set variabel environment di Postman:  
   - `base_url = http://localhost:8080`
4. **Login** dulu (`Auth / Login`) supaya cookie `JSESSIONID` tersimpan, lalu coba endpoint lainnya.

---

## 🔐 Autentikasi
- Model: **Session-based auth** dengan cookie `JSESSIONID`.
- Endpoint publik: `GET /api/movies`, `GET /api/movies/{id}`, `GET /api/movies/{movieId}/showtimes`, `GET /api/showtimes/{scheduleId}/seats`.
- Endpoint yang butuh session: `GET /auth/me`, `POST /api/bookings`, `GET /api/bookings`, `GET /api/bookings/me`.
- Endpoint admin: `/admin/**`.

--- 

## 📚 Endpoint List
> Format tanggal `YYYY-MM-DD`, waktu `HH:mm:ss`, harga desimal `35000.00`.

### 🔐 Auth
| Method | Path | Deskripsi | Body / Params | Respon | Catatan |
|---|---|---|---|---|---|
| POST | `/auth/register` | Registrasi user & set session | `{"userName","userEmail","password"}` | `AuthResult { userId, userName, userEmail, userRole }` | Publik |
| POST | `/auth/login` | Login & set session | `{"userEmail","password"}` | `AuthResult` | Publik |
| GET | `/auth/me` | Info user yang login | – | `AuthResult` | Perlu session |
| POST | `/auth/logout` | Logout (hapus session) | – | `204/void` | – |

### 🎬 Movies
| Method | Path | Deskripsi | Body / Params | Respon | Catatan |
|---|---|---|---|---|---|
| GET | `/api/movies` | List film | – | `Movie[]` | Publik |
| GET | `/api/movies/{id}` | Detail film | Path: `id` | `Movie` | Publik |
| POST | `/admin/movies` | Buat film | `MovieCreateRequest` | `Movie` | Admin |
| PUT | `/admin/movies/{id}` | Ubah film | Body: `Movie` | `Movie` | Admin |
| DELETE | `/admin/movies/{id}` | Hapus film | Path: `id` | `204/void` | Admin |

### 🏟️ Studios
| Method | Path | Deskripsi | Body / Params | Respon | Catatan |
|---|---|---|---|---|---|
| POST | `/admin/studios` | Buat studio | `{"studio_name"}` | `Studio` | Admin |
| GET | `/admin/studios` | List studio | – | `Studio[]` | Admin |
| GET | `/admin/studios/{studioId}` | Detail studio | Path: `studioId` | `Studio` | Admin |
| PUT | `/admin/studios/{studioId}` | Ubah nama | Query: `name` | `Studio` | Admin |
| DELETE | `/admin/studios/{studioId}` | Hapus | Path: `studioId` | `204/void` | Admin |
| POST | `/admin/studios/{studioId}/seats/seed` | Seed kursi grid | Query: `rows, cols, startRow=A` | `204/void` | Admin |

### 💺 Seats
| Method | Path | Deskripsi | Body / Params | Respon | Catatan |
|---|---|---|---|---|---|
| GET | `/admin/studios/{studioId}/seats` | Kursi per studio | Path: `studioId` | `Seats[]` | Admin |
| GET | `/admin/seats/{seatId}` | Detail kursi | Path: `seatId` | `Seats` | Admin |
| POST | `/admin/seats` | Buat kursi | `{"studioId","seatLabel","colNumber"}` | `Seats` | Admin |
| POST | `/admin/seats/bulk` | Buat kursi (bulk) | `SeatCreateRequest[]` | `Seats[]` | Admin |
| PUT | `/admin/seats/{seatId}` | Ubah label/posisi | `{"seatLabel","colNumber"}` | `Seats` | Admin |
| PATCH | `/admin/seats/{seatId}/disabled` | Toggle disabled | Query: `value=true|false` | `Seats` | Admin |
| DELETE | `/admin/seats/{seatId}` | Hapus kursi | Path: `seatId` | `204/void` | Admin |

### ⏱️ Showtimes
| Method | Path | Deskripsi | Body / Params | Respon | Catatan |
|---|---|---|---|---|---|
| GET | `/api/movies/{movieId}/showtimes` | Jadwal film per tanggal | Query: `date` (opsional) | `ShowtimesByDateDto[]` | Publik |
| GET | `/api/showtimes/{scheduleId}/seats` | Peta kursi untuk jadwal | Path: `scheduleId` | `SeatMapDto` | Publik |
| GET | `/admin/showtimes` | List semua jadwal (flat) | – | `Map[]` | Admin |
| POST | `/admin/showtimes` | Buat jadwal | `{"movieId","studioId","date","time","price"}` | `Showtimes` | Admin |
| POST | `/admin/showtimes/bulk` | Buat jadwal (bulk) | `ShowtimesCreateRequest[]` | `Showtimes[]` | Admin |
| PUT | `/admin/showtimes/{scheduleId}` | Ubah jadwal | `ShowtimesCreateRequest` (boleh partial) | `Showtimes` | Admin |
| DELETE | `/admin/showtimes/{scheduleId}` | Hapus jadwal | Path: `scheduleId` | `204/void` | Admin |
| GET | `/admin/showtimes/{scheduleId}` | Detail jadwal | Path: `scheduleId` | `Showtimes` | Admin |

### 🎟️ Bookings
| Method | Path | Deskripsi | Body / Params | Respon | Catatan |
|---|---|---|---|---|---|
| POST | `/api/bookings` | Buat booking **pending/hold** | `{"scheduleId","seatIds":[...]}` | `BookingPendingDto` | Perlu session (fallback `guest` bila tak ada email) |
| GET | `/api/bookings/{id}` | Detail booking | Path: `id` | `Booking` | – |
| GET | `/api/bookings` | Booking milik user | – | `Booking[]` | Perlu session (`USER_ID`) |
| GET | `/admin/bookings` | Semua booking (flat) | – | `AdminBookingRow[]` | Admin |
| GET | `/admin/bookings/{id}` | Detail booking (admin) | Path: `id` | `Booking` | Admin |

### 🎫 Tickets
| Method | Path | Deskripsi | Body / Params | Respon | Catatan |
|---|---|---|---|---|---|
| GET | `/api/bookings/me` | Tiket milik user (flattened) | – | `[ { bookingId, code, movieId, title, poster, scheduleDate, scheduleTime, studioName, total, seatCodes } ]` | Perlu session (`USER_EMAIL`) |

---

## 🧪 Contoh Request/Response

### 1) Register
**POST** `/auth/register`
```json
{
  "userName": "Haikal",
  "userEmail": "haikal@example.com",
  "password": "secret123"
}
```
Response
```json
{
  "userId": 1,
  "userName": "Haikal",
  "userEmail": "haikal@example.com",
  "userRole": "USER"
}
```

### 2) Showtimes by Movie & Date
**GET** `/api/movies/1/showtimes?date=2025-11-12`  
Respon (ringkas):
```json
[
  {
    "date": "2025-11-12",
    "slots": [
      {"studioId":1,"studioName":"Studio 1 Reguler","time":"10:00:00","price":35000.00,"scheduleId": 1},
      {"studioId":2,"studioName":"Studio 2 VIP","time":"16:40:00","price":50000.00,"scheduleId": 2}
    ]
  }
]
```

### 3) Seat Map by Schedule
**GET** `/api/showtimes/1/seats`  
Respon (contoh):
```json
{
  "scheduleId": 1,
  "studioId": 1,
  "rows": ["A","B","C"],
  "seatsPerRow": 12,
  "reserved": ["A1","A2","B7"]
}
```

### 4) Create Booking
**POST** `/api/bookings`
```json
{
  "scheduleId": 1,
  "seatIds": [101, 102]
}
```
Respon (contoh):
```json
{
  "bookingId": 42,
  "code": "TIX-7A2B",
  "scheduleId": 1,
  "seats": ["A1","A2"],
  "total": 70000.00
}
```

---

## ⚠️ Error & Status
- `404 Not Found` — login gagal (`Invalid email or password`), belum login di `/auth/me`, atau resource tidak ditemukan.
- `400 Bad Request` — payload tidak valid.
- `409 Conflict` — kursi sudah dipesan.
- `500 Internal Server Error` — error tak terduga.

--- 
