package smarthome;

public class ACSmart extends PerangkatPintar {
    private int suhuTarget;

    public ACSmart(String idPerangkat, String namaPerangkat, double dayaWatt, int suhuTarget) {
        super(idPerangkat, namaPerangkat, dayaWatt);
        setSuhuTarget(suhuTarget);
    }

    public int getSuhuTarget() {
        return suhuTarget;
    }

    public void setSuhuTarget(int suhuTarget) {
        if (suhuTarget < 16 || suhuTarget > 30) {
            System.out.println("Peringatan: Suhu target harus antara 16-30 derajat.");
        } else {
            this.suhuTarget = suhuTarget;
        }
    }

    @Override
    public double hitungKonsumsiDaya(int jam) {
        return (1.0 + (30 - suhuTarget) * 0.05) * getDayaWatt() * jam;
    }

    @Override
    public void terapkanMode(String mode) {
        if ("HEMAT".equalsIgnoreCase(mode)) {
            setSuhuTarget(25);
        }
    }

    @Override
    public String getStatusInfo() {
        return String.format("%s [%s] - %s | Suhu Target: %d°C",
                getNamaPerangkat(), getIdPerangkat(), isNyala() ? "NYALA" : "MATI", suhuTarget);
    }
}