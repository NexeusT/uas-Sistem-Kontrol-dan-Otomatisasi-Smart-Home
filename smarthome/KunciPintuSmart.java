package smarthome;

public class KunciPintuSmart extends PerangkatPintar {
    private boolean isTerkunci;
    private String pinKeamanan;
    private int percobaanGagal;
    private boolean alarmAktif;

    public KunciPintuSmart(String idPerangkat, String namaPerangkat, double dayaWatt) {
        super(idPerangkat, namaPerangkat, dayaWatt);
        this.isTerkunci = true;
        this.pinKeamanan = "";
        this.percobaanGagal = 0;
        this.alarmAktif = false;
    }

    public boolean isTerkunci() {
        return isTerkunci;
    }

    public void setTerkunci(boolean terkunci) {
        isTerkunci = terkunci;
    }

    public String getPinKeamanan() {
        return pinKeamanan;
    }

    public void setPinKeamanan(String pinKeamanan) {
        this.pinKeamanan = pinKeamanan;
    }

    public int getPercobaanGagal() {
        return percobaanGagal;
    }

    public void setPercobaanGagal(int percobaanGagal) {
        this.percobaanGagal = percobaanGagal;
    }

    public boolean isAlarmAktif() {
        return alarmAktif;
    }

    public void setAlarmAktif(boolean alarmAktif) {
        this.alarmAktif = alarmAktif;
    }

    public void kunciPintu() {
        isTerkunci = true;
        setNyala(false);
    }

    public void bukaPintu(String pin) {
        if (pin.equals(pinKeamanan)) {
            isTerkunci = false;
            setNyala(true);
            percobaanGagal = 0;
        } else {
            percobaanGagal++;
            if (percobaanGagal >= 3) {
                alarmAktif = true;
                System.out.println("ALERT KEAMANAN: Terlalu banyak percobaan salah! Alarm diaktifkan.");
            }
        }
    }

    @Override
    public double hitungKonsumsiDaya(int jam) {
        return getDayaWatt() * jam;
    }

    @Override
    public void terapkanMode(String mode) {
        if ("HEMAT".equalsIgnoreCase(mode)) {
            setTerkunci(true);
            setNyala(false);
        }
    }

    @Override
    public String getStatusInfo() {
        return String.format("%s [%s] - %s | Kunci: %s | Alarm: %s",
                getNamaPerangkat(), getIdPerangkat(), isNyala() ? "NYALA" : "MATI",
                isTerkunci ? "TERKUNCI" : "TERBUKA", alarmAktif ? "AKTIF" : "NONAKTIF");
    }
}