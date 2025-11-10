[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/lI5-VUUL)
## **`Information for the Final Project Repository`**

### **`Title: TixNow`**

---

### **`Kelompok 7:`**

- **Devin Arjuna Christyantino**
- **Fatihah Nur Amalia Purnomo**
- **Hanifa Salsabila**
- **Muhammad Raditya Haikal mumtaz**
- **Arvi Rizqi Fadhila**

---

### `🎬 Cinema — REST API Documentation (Backend)`

**Base URL**:
```
http://localhost:8080
```

**Database**:
```
/materials/cinema.sql
```

> **Notes**
> - Semua endpoint punya **paginated** version menggunakan `?page=&size=` dan **unpaged** “Get All” version menggunakan tanda slash (`/api/<resource>/`).
> - `page` is **0-indexed** (page pertama = 0). `size` adalah jumlah item per halaman.

---

#### 🔐 Auth
| Method | Path | Query | Body (JSON) | Keterangan |
|---|---|---|---|---|
| POST | `/api/auth/register` | – | `{"name":"Haikal","email":"haikal@example.com","password":"secret123"}` | Register user baru |
| POST | `/api/auth/login` | – | `{"email":"haikal@example.com","password":"secret123"}` | Login simple (tanpa JWT) |
| GET | `/api/auth/users/` | – | – | Ambil semua user yang terdaftar |

---

#### ⏱️ Showtimes
| Method | Path | Query | Body (JSON) | Keterangan |
|---|---|---|---|---|
| POST | `/api/showtimes` | – | `{"scheduleDate":"2025-11-06","scheduleTime":"19:30:00","price":50000.0}` | Buat jadwal tayang |
| GET | `/api/showtimes` | `page=0&size=10` | – | List jadwal (paginated) |
| GET | `/api/showtimes/{id}` | – | – | Detail jadwal by ID |
| GET | `/api/showtimes/` | – | – | **Get All** jadwal (tanpa paging) |
| PUT | `/api/showtimes/{id}` | – | `{"scheduleDate":"2025-11-07","scheduleTime":"20:00:00","price":55000.0}` | Update jadwal |
| DELETE | `/api/showtimes/{id}` | – | – | Hapus jadwal |

---

#### 🎥 Movies
| Method | Path | Query | Body (JSON) | Keterangan |
|---|---|---|---|---|
| POST | `/api/movies` | – | `{"scheduleId":1,"movieName":"Avengers","movieGenre":"Action","movieDuration":150,"movieDescription":"...","moviePoster":"https://..."}` | Buat film baru (terkait jadwal) |
| GET | `/api/movies` | `page=0&size=10` | – | List film (paginated) |
| GET | `/api/movies/{id}` | – | – | Detail film by ID |
| GET | `/api/movies/` | – | – | **Get All** film (tanpa paging) |
| PUT | `/api/movies/{id}` | – | `{"scheduleId":1,"movieName":"Avengers: Updated","movieGenre":"Action","movieDuration":155,"movieDescription":"...","moviePoster":"https://..."}` | Update film |
| DELETE | `/api/movies/{id}` | – | – | Hapus film |

---

#### 💺 Seats (Admin)
| Method | Path | Query | Body (JSON) | Keterangan |
|---|---|---|---|---|
| POST | `/api/seats` | – | `{"colNumber":7,"seatLabel":"A7","seatStatus":"AVAILABLE"}` | Buat kursi |
| GET | `/api/seats` | `page=0&size=10` | – | List kursi (paginated) |
| GET | `/api/seats/{id}` | – | – | Detail kursi by ID |
| GET | `/api/seats/` | – | – | **Get All** kursi (tanpa paging) |
| PUT | `/api/seats/{id}` | – | `{"colNumber":8,"seatLabel":"A8","seatStatus":"RESERVED"}` | Update kursi |
| DELETE | `/api/seats/{id}` | – | – | Hapus kursi |

---

#### 🏟️ Studios (Admin)
| Method | Path | Query | Body (JSON) | Keterangan |
|---|---|---|---|---|
| POST | `/api/studios` | – | `{"seatId":1,"studioName":"Studio 1"}` | Buat studio |
| GET | `/api/studios` | `page=0&size=10` | – | List studio (paginated) |
| GET | `/api/studios/{id}` | – | – | Detail studio by ID |
| GET | `/api/studios/` | – | – | **Get All** studio (tanpa paging) |
| PUT | `/api/studios/{id}` | – | `{"seatId":1,"studioName":"Studio 1 - Updated"}` | Update studio |
| DELETE | `/api/studios/{id}` | – | – | Hapus studio |


---

#### 🎟️ Bookings
| Method | Path | Query | Body (JSON) | Keterangan |
|---|---|---|---|---|
| POST | `/api/bookings` | – | `{"userId":1,"movieId":1,"studioId":1,"ticketCode":"ABC123456","bookCount":2}` | Buat pemesanan |
| GET | `/api/bookings` | `page=0&size=10` | – | List booking (paginated) |
| GET | `/api/bookings/{id}` | – | – | Detail booking by ID |
| GET | `/api/bookings/` | – | – | **Get All** booking (tanpa paging) |
| PUT | `/api/bookings/{id}` | – | `{"userId":1,"movieId":1,"studioId":1,"ticketCode":"ABC123456-UPDATED","bookCount":3}` | Update booking |
| DELETE | `/api/bookings/{id}` | – | – | Hapus booking |

---

#### 💳 Payments
| Method | Path | Query | Body (JSON) | Keterangan |
|---|---|---|---|---|
| POST | `/api/payments` | – | `{"bookingId":1,"paymentMethod":"VA-BCA","paymentAmount":120000.0,"paymentStatus":"PAID","paidAt":"2025-11-06T12:20:30Z"}` | Buat pembayaran untuk booking |
| GET | `/api/payments` | `page=0&size=10[&bookingId=1]` | – | List pembayaran (paginated, opsional filter `bookingId`) |
| GET | `/api/payments/{id}` | – | – | Detail pembayaran by ID |
| GET | `/api/payments/` | – | – | **Get All** pembayaran (tanpa paging) |
| PUT | `/api/payments/{id}` | – | `{"bookingId":1,"paymentMethod":"VA-BCA","paymentAmount":150000.0,"paymentStatus":"PAID","paidAt":"2025-11-06T13:00:00Z"}` | Update pembayaran |
| DELETE | `/api/payments/{id}` | – | – | Hapus pembayaran |

---

#### 🔁 API Response
- **200 OK** — Berhasil (GET/PUT/DELETE)
- **201 Created** — Berhasil membuat resource (POST)
- **400 Bad Request** — Validasi gagal / payload tidak sesuai
- **404 Not Found** — Resource tidak ditemukan
- **409 Conflict** — Duplikasi kode tiket, constraint data, dsb.

---

### **`Ketentuan Repository:`**

- 💻 Fokus pada pengerjaan kelompok masing-masing.
- 🤓 Untuk kelompok lain bisa sharing
---

### **`Design & Documentation:`**

- [Slide of Presentation](https://www.canva.com/design/DAG3u-aDqFI/I4EXx6YDBsUtojB6AFdEEQ/edit?utm_content=DAG3u-aDqFI&utm_campaign=designshare&utm_medium=link2&utm_source=sharebutton)
- [BPMN - Draw IO](https://drive.google.com/drive/folders/1Am_voXcXuYSaSZugbofI166zIcKEGB19?usp=sharing)
- [Entity Relational Diagram - Draw IO](https://drive.google.com/drive/folders/1Am_voXcXuYSaSZugbofI166zIcKEGB19?usp=sharing)
- [Data Dummy - Google Sheet](#)
- [Progress of Project - Google Sheet](https://docs.google.com/spreadsheets/d/1D1iJxd9eUz-Rxc-xeHk6zV8JVaBlLiQ4F5NBKOkv2FU/edit?usp=sharing)
- [Figma](https://www.figma.com/proto/ZXAeYeKcu4mk2qwAEoA8Ml/TixNow?node-id=6-12&t=XKdU27nikR473Fbu-1&scaling=min-zoom&content-scaling=fixed&page-id=0%3A1&starting-point-node-id=6%3A12)


---

### **`Screenshot:`**

- Dashboard (Example)

---

### **`Ketentuan Implementasi Repository:`**

- Silahkan clone repository yang sudah disediakan untuk setiap kelompoknya masing-masing.
- Setalah clone, silahkan masukkan folder project **`backend`** & **`frontend`** yang nanti teman-teman buat.
- Untuk folder **`materials`** bisa diarsipkan dari **`hasil akhir final project`** export dari:
  - **Testing endpoint pada postman dengan extension `.postman_collection`**
  - **Database project dengan extension `.sql`**
  - **Create folder `images` untuk menempatkan gambar screenshot project**
    **`NOTE:` di bawah ini merupakan contoh struktur dari folder project.**

```
|-- .gitignore
|-- README.md
|-- materials
    |-- endpoint.postman_collection
    |-- database.sql
    |-- images
        |-- image1.png(jpg,..etc)
|-- serverapp
    |-- .mvn
    |-- src
        |-- main
        |-- test/java/id/co/mii/serverapp
    |-- .gitignore
    |-- mvnw
    |-- mvwn.cmd
    |-- pom.xml
|-- clientapp
    |-- .mvn
    |-- src
        |-- main
        |-- test/java/id/co/mii/clientapp
    |-- .gitignore
    |-- mvnw
    |-- mvwn.cmd
    |-- pom.xml
```
---
