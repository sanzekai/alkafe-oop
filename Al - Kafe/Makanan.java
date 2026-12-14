public class Makanan extends MenuItem {
    private String levelPedas;
    private double biayaKemasan;

    public Makanan(String kodeMenu, String namaMenu, double hargaDasar, int stok,
                   String levelPedas, double biayaKemasan) {
        super(kodeMenu, namaMenu, hargaDasar, stok);
        this.levelPedas = levelPedas;
        this.biayaKemasan = biayaKemasan;
    }

    @Override
    public double hitungHargaJual() {
        return getHargaDasar() + biayaKemasan;
    }

    @Override
    public String getDeskripsiVarian() {
        return "Makanan | Pedas: " + levelPedas + " (+Pack Rp" + (int)biayaKemasan + ")";
    }
}
