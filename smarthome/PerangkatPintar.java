package smarthome;

public abstract class PerangkatPintar implements KontrolPerangkat {
    private String idPerangkat;
    private String namaPerangkat;
    private boolean isNyala;
    private double dayaWatt;

    public PerangkatPintar(String idPerangkat, String namaPerangkat, double dayaWatt) {
        this.idPerangkat = idPerangkat;
        this.namaPerangkat = namaPerangkat;
        this.dayaWatt = dayaWatt;
        this.isNyala = false;
    }

    public String getIdPerangkat() {
        return idPerangkat;
    }

    public void setIdPerangkat(String idPerangkat) {
        this.idPerangkat = idPerangkat;
    }

    public String getNamaPerangkat() {
        return namaPerangkat;
    }

    public void setNamaPerangkat(String namaPerangkat) {
        this.namaPerangkat = namaPerangkat;
    }

    public boolean isNyala() {
        return isNyala;
    }

    public void setNyala(boolean nyala) {
        isNyala = nyala;
    }

    public double getDayaWatt() {
        return dayaWatt;
    }

    public void setDayaWatt(double dayaWatt) {
        this.dayaWatt = dayaWatt;
    }

    @Override
    public void nyalakan() {
        this.isNyala = true;
    }

    @Override
    public void matikan() {
        this.isNyala = false;
    }

    @Override
    public String getStatusInfo() {
        return String.format("%s [%s] - %s", namaPerangkat, idPerangkat, isNyala ? "NYALA" : "MATI");
    }

    public abstract double hitungKonsumsiDaya(int jam);
    public abstract void terapkanMode(String mode);
}