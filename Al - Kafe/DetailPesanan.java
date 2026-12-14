public class DetailPesanan {
    private MenuItem menu;
    private int jumlah;
    private double subtotal;

    public DetailPesanan(MenuItem menu, int jumlah) {
        this.menu = menu;
        this.jumlah = jumlah;
        // Dynamic Dispatch ke subclass Minuman / Makanan
        this.subtotal = menu.hitungHargaJual() * jumlah;
    }

    public MenuItem getMenu() { return menu; }
    public int getJumlah() { return jumlah; }
    public double getSubtotal() { return subtotal; }
}
