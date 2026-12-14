package smarthome;

public class PerintahNyalakanSemua implements PerintahOtomatisasi {
    private Ruangan ruangan;

    public PerintahNyalakanSemua(Ruangan ruangan) {
        this.ruangan = ruangan;
    }

    @Override
    public void eksekusi() {
        for (PerangkatPintar perangkat : ruangan.getDaftarPerangkat()) {
            perangkat.nyalakan();
        }
    }

    @Override
    public String getNamaPerintah() {
        return "Nyalakan Semua";
    }
}