package smarthome;

import java.util.List;

public class PerintahModeHemat implements PerintahOtomatisasi {
    private List<Ruangan> daftarRuangan;

    public PerintahModeHemat(List<Ruangan> daftarRuangan) {
        this.daftarRuangan = daftarRuangan;
    }

    @Override
    public void eksekusi() {
        for (Ruangan ruangan : daftarRuangan) {
            for (PerangkatPintar perangkat : ruangan.getDaftarPerangkat()) {
                if (perangkat.isNyala()) {
                    perangkat.terapkanMode("HEMAT");
                }
            }
        }
    }

    @Override
    public String getNamaPerintah() {
        return "Mode Hemat";
    }
}