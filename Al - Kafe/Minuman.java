public class Minuman extends MenuItem {
    private String ukuranCup; // Regular / Large
    private boolean dingin;

    public Minuman(String kodeMenu, String namaMenu, double hargaDasar, int stok,
                   String ukuranCup, boolean dingin) {
        super(kodeMenu, namaMenu, hargaDasar, stok);
        this.ukuranCup = ukuranCup;
        this.dingin = dingin;
    }

    @Override
    public double hitungHargaJual() {
        // Tambahan Rp3.000 jika ukuran Large
        return ukuranCup.equalsIgnoreCase("Large") ? getHargaDasar() + 3000 : getHargaDasar();
    }

    @Override
    public String getDeskripsiVarian() {
        return "Minuman | " + (dingin ? "Ice" : "Hot") + " (" + ukuranCup + ")";
    }
}