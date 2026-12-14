public class DetailPesanan {
    private Menu menu;
    private int jumlah;

    public DetailPesanan(Menu menu, int jumlah) {
        this.menu = menu;
        this.jumlah = jumlah;
    }

    public double hitungSubtotal() {
        if (menu == null) {
            return 0.0;
        }
        return menu.getHarga() * jumlah;
    }

    public Menu getMenu() {
        return menu;
    }

    public String getNama() {
        return (menu != null) ? menu.getNama() : "";
    }

    public int getJumlah() {
        return jumlah;
    }
}


