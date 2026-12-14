package smarthome;

public class LampuSmart extends PerangkatPintar {
    private int tingkatKecerahan;
    private String warna;

    public LampuSmart(String idPerangkat, String namaPerangkat, double dayaWatt, int tingkatKecerahan, String warna) {
        super(idPerangkat, namaPerangkat, dayaWatt);
        setTingkatKecerahan(tingkatKecerahan);
        this.warna = warna;
    }

    public int getTingkatKecerahan() {
        return tingkatKecerahan;
    }

    public void setTingkatKecerahan(int tingkatKecerahan) {
        if (tingkatKecerahan < 0) {
            this.tingkatKecerahan = 0;
        } else if (tingkatKecerahan > 100) {
            this.tingkatKecerahan = 100;
        } else {
            this.tingkatKecerahan = tingkatKecerahan;
        }
    }

    public String getWarna() {
        return warna;
    }

    public void setWarna(String warna) {
        this.warna = warna;
    }

    @Override
    public double hitungKonsumsiDaya(int jam) {
        return (getDayaWatt() * (tingkatKecerahan / 100.0)) * jam;
    }

    @Override
    public void terapkanMode(String mode) {
        if ("HEMAT".equalsIgnoreCase(mode)) {
            setTingkatKecerahan(30);
        }
    }

    @Override
    public String getStatusInfo() {
        return String.format("%s [%s] - %s | Kecerahan: %d%% | Warna: %s",
                getNamaPerangkat(), getIdPerangkat(), isNyala() ? "NYALA" : "MATI", tingkatKecerahan, warna);
    }
}