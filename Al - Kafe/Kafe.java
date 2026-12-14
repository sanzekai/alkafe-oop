import java.util.ArrayList;
import java.util.List;

public class Kafe {
    private String namaKafe;
    private String alamat;
    // Aggregation: MenuItem dibuat terpisah dan dapat berdiri sendiri
    private List<MenuItem> daftarMenu;

    public Kafe(String namaKafe, String alamat) {
        this.namaKafe = namaKafe;
        this.alamat = alamat;
        this.daftarMenu = new ArrayList<>();
    }
    
    

    public String getNamaKafe() { return namaKafe; }
    public String getAlamat() { return alamat; }
    public List<MenuItem> getDaftarMenu() { return daftarMenu; }

    public void tambahMenu(MenuItem item) {
        daftarMenu.add(item);
    }

    public MenuItem cariMenu(String kode) {
        for (MenuItem m : daftarMenu) {
            if (m.getKodeMenu().equalsIgnoreCase(kode)) {
                return m;
            }
        }
        return null;
    }
}
