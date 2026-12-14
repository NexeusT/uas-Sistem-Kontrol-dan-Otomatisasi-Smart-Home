package smarthome;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LogAktivitas {
    private String waktu;
    private String pesan;

    public LogAktivitas(String pesan) {
        this.waktu = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        this.pesan = pesan;
    }

    public String getWaktu() {
        return waktu;
    }

    public void setWaktu(String waktu) {
        this.waktu = waktu;
    }

    public String getPesan() {
        return pesan;
    }

    public void setPesan(String pesan) {
        this.pesan = pesan;
    }

    public void tampilkanLog() {
        System.out.println("[" + waktu + "] " + pesan);
    }
}