public abstract class MenuItem {
    private String kodeMenu;
    private String namaMenu;
    private double hargaDasar;
    private int stok;

    public MenuItem(String kodeMenu, String namaMenu, double hargaDasar, int stok) {
        if (hargaDasar < 0 || stok < 0) {
            throw new IllegalArgumentException("Harga dan stok tidak boleh negatif.");
        }
        this.kodeMenu = kodeMenu;
        this.namaMenu = namaMenu;
        this.hargaDasar = hargaDasar;
        this.stok = stok;
    }

    public String getKodeMenu() { return kodeMenu; }
    public String getNamaMenu() { return namaMenu; }
    public double getHargaDasar() { return hargaDasar; }
    public int getStok() { return stok; }

    public void tambahStok(int jumlah) {
        if (jumlah > 0) this.stok += jumlah;
    }

    public void kurangiStok(int jumlah) {
        if (jumlah <= 0) throw new IllegalArgumentException("Jumlah beli minimal 1.");
        if (jumlah > this.stok) {
            throw new IllegalStateException("Stok " + namaMenu + " kurang (sisa: " + stok + ").");
        }
        this.stok -= jumlah;
    }

    // Abstract methods untuk Dynamic Dispatch
    // lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua. Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris nisi ut aliquip ex ea commodo consequat. Duis aute irure dolor in reprehenderit in voluptate velit esse cillum dolore eu fugiat nulla pariatur. Excepteur sint occaecat cupidatat non proident, sunt in culpa qui officia deserunt mollit anim id est laborum.
    public abstract double hitungHargaJual();
    public abstract String getDeskripsiVarian();
}