public class Mainan extends MenuItem {
    private String jenisMainan;

    public Mainan(String kodeMenu, String namaMenu, double harga, String jenisMainan) {
        super(kodeMenu, namaMenu, harga);
        this.jenisMainan = jenisMainan;
    }

    public String getJenisMainan() {
        return jenisMainan;
    }

    @Override
    public String toString() {
        return super.toString() + ", Jenis Mainan: " + jenisMainan;
    }
}