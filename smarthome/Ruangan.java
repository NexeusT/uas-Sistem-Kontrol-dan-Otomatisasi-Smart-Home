package smarthome;

import java.util.ArrayList;
import java.util.List;

public class Ruangan {
    private String namaRuangan;
    private List<PerangkatPintar> daftarPerangkat;

    public Ruangan(String namaRuangan) {
        this.namaRuangan = namaRuangan;
        this.daftarPerangkat = new ArrayList<>();
    }

    public String getNamaRuangan() {
        return namaRuangan;
    }

    public void setNamaRuangan(String namaRuangan) {
        this.namaRuangan = namaRuangan;
    }

    public List<PerangkatPintar> getDaftarPerangkat() {
        return daftarPerangkat;
    }

    public void tambahPerangkat(PerangkatPintar perangkat) {
        daftarPerangkat.add(perangkat);
    }
}