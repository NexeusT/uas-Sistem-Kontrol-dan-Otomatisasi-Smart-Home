package smarthome;

import java.util.List;

public class KalkulatorEnergi {
    private double tarifPerKwh = 1444.70;

    public double getTarifPerKwh() {
        return tarifPerKwh;
    }

    public void setTarifPerKwh(double tarifPerKwh) {
        this.tarifPerKwh = tarifPerKwh;
    }

    public double hitungTotalKwh(List<Ruangan> daftarRuangan, int jam) {
        double totalWattJam = 0;
        for (Ruangan ruangan : daftarRuangan) {
            for (PerangkatPintar perangkat : ruangan.getDaftarPerangkat()) {
                if (perangkat.isNyala()) {
                    totalWattJam += perangkat.hitungKonsumsiDaya(jam);
                }
            }
        }
        return totalWattJam / 1000.0;
    }

    public double hitungEstimasiBiaya(List<Ruangan> daftarRuangan, int jam) {
        return hitungTotalKwh(daftarRuangan, jam) * tarifPerKwh;
    }
}