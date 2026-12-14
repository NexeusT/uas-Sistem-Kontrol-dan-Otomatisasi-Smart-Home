package smarthome;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        SmartHomeHub hub = new SmartHomeHub("Smart Home UAS");

        // Seed 2 rooms with sample devices
        Ruangan ruangTamu = new Ruangan("Ruang Tamu");
        Ruangan kamarUtama = new Ruangan("Kamar Utama");

        LampuSmart lampu1 = new LampuSmart("L001", "Lampu Utama", 10, 80, "Putih");
        ACSmart ac1 = new ACSmart("A001", "AC Ruang Tamu", 900, 24);
        KunciPintuSmart kunci1 = new KunciPintuSmart("K001", "Kunci Pintu Utama", 5);
        kunci1.setPinKeamanan("1234");

        LampuSmart lampu2 = new LampuSmart("L002", "Lampu Kamar", 8, 60, "Kuning");
        ACSmart ac2 = new ACSmart("A002", "AC Kamar", 700, 26);
        KunciPintuSmart kunci2 = new KunciPintuSmart("K002", "Kunci Pintu Kamar", 5);
        kunci2.setPinKeamanan("5678");

        ruangTamu.tambahPerangkat(lampu1);
        ruangTamu.tambahPerangkat(ac1);
        ruangTamu.tambahPerangkat(kunci1);

        kamarUtama.tambahPerangkat(lampu2);
        kamarUtama.tambahPerangkat(ac2);
        kamarUtama.tambahPerangkat(kunci2);

        hub.addRuangan(ruangTamu);
        hub.addRuangan(kamarUtama);

        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        List<Ruangan> ruanganList = new ArrayList<>();

        while (running) {
            ruanganList = hub.getDaftarRuangan();
            System.out.println("\n=== MENU SMART HOME ===");
            System.out.println("1. Tampilkan status semua ruangan & perangkat");
            System.out.println("2. Tambah ruangan");
            System.out.println("3. Tambah perangkat ke ruangan");
            System.out.println("4. Kontrol perangkat individual (on/off, brightness/temp)");
            System.out.println("5. Jalankan otomasi: Mode Hemat");
            System.out.println("6. Jalankan otomasi: Nyalakan Semua di Ruangan");
            System.out.println("7. Hitung energi (kWh) & biaya (Rp) per jam");
            System.out.println("8. Test Kunci Pintu PIN (3x salah = alarm)");
            System.out.println("9. Lihat log aktivitas");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");

            int pilihan = scanner.nextInt();
            scanner.nextLine();

            switch (pilihan) {
                case 1:
                    hub.showStatus();
                    break;

                case 2:
                    System.out.print("Nama ruangan baru: ");
                    String namaRuang = scanner.nextLine();
                    hub.addRuangan(new Ruangan(namaRuang));
                    System.out.println("Ruangan ditambahkan.");
                    break;

                case 3:
                    System.out.println("Pilih ruangan:");
                    for (int i = 0; i < ruanganList.size(); i++) {
                        System.out.println("  " + (i + 1) + ". " + ruanganList.get(i).getNamaRuangan());
                    }
                    System.out.print("Nomor ruangan: ");
                    int idxRuang = scanner.nextInt() - 1;
                    scanner.nextLine();

                    if (idxRuang >= 0 && idxRuang < ruanganList.size()) {
                        Ruangan target = ruanganList.get(idxRuang);
                        System.out.println("Jenis perangkat:");
                        System.out.println("  1. Lampu Smart");
                        System.out.println("  2. AC Smart");
                        System.out.println("  3. Kunci Pintu Smart");
                        System.out.print("Pilih: ");
                        int jenis = scanner.nextInt();
                        scanner.nextLine();

                        System.out.print("ID Perangkat: ");
                        String id = scanner.nextLine();
                        System.out.print("Nama Perangkat: ");
                        String nama = scanner.nextLine();
                        System.out.print("Daya Watt: ");
                        double watt = scanner.nextDouble();
                        scanner.nextLine();

                        switch (jenis) {
                            case 1:
                                System.out.print("Kecerahan (0-100): ");
                                int kecerahan = scanner.nextInt();
                                scanner.nextLine();
                                System.out.print("Warna: ");
                                String warna = scanner.nextLine();
                                target.tambahPerangkat(new LampuSmart(id, nama, watt, kecerahan, warna));
                                break;
                            case 2:
                                System.out.print("Suhu target (16-30): ");
                                int suhu = scanner.nextInt();
                                scanner.nextLine();
                                target.tambahPerangkat(new ACSmart(id, nama, watt, suhu));
                                break;
                            case 3:
                                KunciPintuSmart kunci = new KunciPintuSmart(id, nama, watt);
                                System.out.print("PIN keamanan: ");
                                String pin = scanner.nextLine();
                                kunci.setPinKeamanan(pin);
                                target.tambahPerangkat(kunci);
                                break;
                        }
                        System.out.println("Perangkat ditambahkan.");
                    } else {
                        System.out.println("Ruangan tidak valid.");
                    }
                    break;

                case 4:
                    System.out.println("Pilih ruangan:");
                    for (int i = 0; i < ruanganList.size(); i++) {
                        System.out.println("  " + (i + 1) + ". " + ruanganList.get(i).getNamaRuangan());
                    }
                    System.out.print("Nomor ruangan: ");
                    int idxR = scanner.nextInt() - 1;
                    scanner.nextLine();

                    if (idxR >= 0 && idxR < ruanganList.size()) {
                        Ruangan target = ruanganList.get(idxR);
                        List<PerangkatPintar> perangkatList = target.getDaftarPerangkat();
                        System.out.println("Pilih perangkat:");
                        for (int i = 0; i < perangkatList.size(); i++) {
                            System.out.println("  " + (i + 1) + ". " + perangkatList.get(i).getStatusInfo());
                        }
                        System.out.print("Nomor perangkat: ");
                        int idxP = scanner.nextInt() - 1;
                        scanner.nextLine();

                        if (idxP >= 0 && idxP < perangkatList.size()) {
                            PerangkatPintar p = perangkatList.get(idxP);
                            System.out.println("1. Nyalakan");
                            System.out.println("2. Matikan");
                            if (p instanceof LampuSmart) {
                                System.out.println("3. Atur kecerahan");
                            } else if (p instanceof ACSmart) {
                                System.out.println("3. Atur suhu target");
                            } else if (p instanceof KunciPintuSmart) {
                                System.out.println("3. Kunci/Buka pintu");
                            }
                            System.out.print("Pilih: ");
                            int aksi = scanner.nextInt();
                            scanner.nextLine();

                            switch (aksi) {
                                case 1:
                                    p.nyalakan();
                                    System.out.println("Dinyalakan.");
                                    break;
                                case 2:
                                    p.matikan();
                                    System.out.println("Dimatikan.");
                                    break;
                                case 3:
                                    if (p instanceof LampuSmart) {
                                        System.out.print("Kecerahan baru (0-100): ");
                                        int k = scanner.nextInt();
                                        scanner.nextLine();
                                        ((LampuSmart) p).setTingkatKecerahan(k);
                                    } else if (p instanceof ACSmart) {
                                        System.out.print("Suhu baru (16-30): ");
                                        int s = scanner.nextInt();
                                        scanner.nextLine();
                                        ((ACSmart) p).setSuhuTarget(s);
                                    } else if (p instanceof KunciPintuSmart) {
                                        KunciPintuSmart kp = (KunciPintuSmart) p;
                                        if (kp.isTerkunci()) {
                                            System.out.print("Masukkan PIN: ");
                                            String pinInput = scanner.nextLine();
                                            kp.bukaPintu(pinInput);
                                        } else {
                                            kp.kunciPintu();
                                            System.out.println("Pintu terkunci.");
                                        }
                                    }
                                    break;
                            }
                        }
                    }
                    break;

                case 5:
                    hub.executePerintah(new PerintahModeHemat(hub.getDaftarRuangan()));
                    System.out.println("Mode Hemat dieksekusi.");
                    break;

                case 6:
                    System.out.println("Pilih ruangan:");
                    for (int i = 0; i < ruanganList.size(); i++) {
                        System.out.println("  " + (i + 1) + ". " + ruanganList.get(i).getNamaRuangan());
                    }
                    System.out.print("Nomor ruangan: ");
                    int idxN = scanner.nextInt() - 1;
                    scanner.nextLine();

                    if (idxN >= 0 && idxN < ruanganList.size()) {
                        hub.executePerintah(new PerintahNyalakanSemua(ruanganList.get(idxN)));
                        System.out.println("Semua perangkat di ruangan dinyalakan.");
                    }
                    break;

                case 7:
                    System.out.print("Durasi (jam): ");
                    int jam = scanner.nextInt();
                    scanner.nextLine();

                    KalkulatorEnergi kalkulator = new KalkulatorEnergi();
                    double kwh = kalkulator.hitungTotalKwh(hub.getDaftarRuangan(), jam);
                    double biaya = kalkulator.hitungEstimasiBiaya(hub.getDaftarRuangan(), jam);
                    System.out.printf("Total: %.3f kWh | Estimasi biaya: Rp %.2f%n", kwh, biaya);
                    break;

                case 8:
                    System.out.println("Pilih kunci pintu:");
                    for (int i = 0; i < ruanganList.size(); i++) {
                        Ruangan r = ruanganList.get(i);
                        for (PerangkatPintar p : r.getDaftarPerangkat()) {
                            if (p instanceof KunciPintuSmart) {
                                System.out.println("  [" + p.getIdPerangkat() + "] " + p.getNamaPerangkat() + " di " + r.getNamaRuangan());
                            }
                        }
                    }
                    System.out.print("ID Kunci: ");
                    String idKunci = scanner.nextLine();
                    KunciPintuSmart targetKunci = null;
                    for (Ruangan r : ruanganList) {
                        for (PerangkatPintar p : r.getDaftarPerangkat()) {
                            if (p.getIdPerangkat().equals(idKunci) && p instanceof KunciPintuSmart) {
                                targetKunci = (KunciPintuSmart) p;
                                break;
                            }
                        }
                    }
                    if (targetKunci != null) {
                        System.out.print("Masukkan PIN: ");
                        String pinTest = scanner.nextLine();
                        targetKunci.bukaPintu(pinTest);
                    } else {
                        System.out.println("Kunci tidak ditemukan.");
                    }
                    break;

                case 9:
                    hub.showLogs();
                    break;

                case 0:
                    running = false;
                    System.out.println("Keluar...");
                    break;

                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }
        scanner.close();
    }
}