package smarthome;

import java.util.ArrayList;
import java.util.List;

public class SmartHomeHub {
    private String namaRumah;
    private List<Ruangan> daftarRuangan;
    private List<LogAktivitas> daftarLog;

    public SmartHomeHub(String namaRumah) {
        this.namaRumah = namaRumah;
        this.daftarRuangan = new ArrayList<>();
        this.daftarLog = new ArrayList<>();
    }

    public String getNamaRumah() {
        return namaRumah;
    }

    public void setNamaRumah(String namaRumah) {
        this.namaRumah = namaRumah;
    }

    public List<Ruangan> getDaftarRuangan() {
        return daftarRuangan;
    }

    public List<LogAktivitas> getDaftarLog() {
        return daftarLog;
    }

    public void addRuangan(Ruangan ruangan) {
        daftarRuangan.add(ruangan);
        daftarLog.add(new LogAktivitas("Ruangan ditambahkan: " + ruangan.getNamaRuangan()));
    }

    public void executePerintah(PerintahOtomatisasi perintah) {
        perintah.eksekusi();
        daftarLog.add(new LogAktivitas("Dieksekusi: " + perintah.getNamaPerintah()));
    }

    public void showStatus() {
        System.out.println("=== " + namaRumah + " ===");
        for (Ruangan ruangan : daftarRuangan) {
            System.out.println("--- " + ruangan.getNamaRuangan() + " ---");
            for (PerangkatPintar perangkat : ruangan.getDaftarPerangkat()) {
                System.out.println("  " + perangkat.getStatusInfo());
            }
        }
    }

    public void showLogs() {
        System.out.println("=== Log Aktivitas ===");
        if (daftarLog.isEmpty()) {
            System.out.println("  (belum ada log)");
        } else {
            for (LogAktivitas log : daftarLog) {
                log.tampilkanLog();
            }
        }
    }
}