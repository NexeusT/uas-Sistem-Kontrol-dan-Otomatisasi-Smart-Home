# Sistem Kontrol dan Otomatisasi Smart Home (UAS PBO)

**Nama:** Naufal Zaki
**NRP:** 3125600056  
**Kelas:** D4 IT B

## Video Presentasi & Demo Program
Tonton penjelasan arsitektur OOP dan demo program melalui tautan berikut:  
👉 **[Klik di sini untuk menonton video presentasi di YouTube](https://youtu.be/3Lr7JqchTQY)**

## Struktur Class & Konsep OOP
Proyek ini dibangun menggunakan bahasa Java dengan menerapkan pilar Pemrograman Berorientasi Objek:
* **Interface:** `KontrolPerangkat`, `PerintahOtomatisasi`
* **Abstract Class & Inheritance:** `PerangkatPintar` sebagai superclass dari `LampuSmart`, `ACSmart`, dan `KunciPintuSmart`
* **Encapsulation:** Validasi rentang nilai pada `suhuTarget` (16–30°C), `tingkatKecerahan` (0–100%), dan keamanan `pinKeamanan`
* **Polymorphism & Command Pattern:** Eksekusi `PerintahModeHemat` dan `PerintahNyalakanSemua`
* **Composition, Aggregation & Dependency:** Relasi antara `SmartHomeHub`, `Ruangan`, `LogAktivitas`, dan `KalkulatorEnergi`

## Cara Menjalankan Program
```bash
javac smarthome/*.java
java smarthome.Main