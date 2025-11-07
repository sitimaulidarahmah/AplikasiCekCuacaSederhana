public class weatherData {
    private String kota;
    private String kondisi;
    private double suhu;
    private int kelembapan;
    private double angin;

    public weatherData(String kota, String kondisi, double suhu, int kelembapan, double angin) {
        this.kota = kota;
        this.kondisi = kondisi;
        this.suhu = suhu;
        this.kelembapan = kelembapan;
        this.angin = angin;
    }

    public String getKota() {
        return kota;
    }

    public String getKondisi() {
        return kondisi;
    }

    public double getSuhu() {
        return suhu;
    }

    public int getKelembapan() {
        return kelembapan;
    }

    public double getAngin() {
        return angin;
    }
}
