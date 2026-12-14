import java.util.ArrayList;

public class Pesanan {
    private String nomorPesanan;
    private ArrayList<DetailPesanan> detailPesananList;

    public Pesanan(String nomorPesanan) {
        this.nomorPesanan = nomorPesanan;
        this.detailPesananList = new ArrayList<>();
    }

    public Pesanan(String nomorPesanan, ArrayList<DetailPesanan> detailPesananList) {
        this.nomorPesanan = nomorPesanan;
        this.detailPesananList = (detailPesananList != null) ? detailPesananList : new ArrayList<>();
    }


    public void tambahDetail(DetailPesanan detail) {
        if (detail != null) {
            detailPesananList.add(detail);
        }
    }

    public double hitungsubtotal() {
        double total = 0.0;
        for (DetailPesanan detail : detailPesananList) {
            total += detail.hitungSubtotal();
        }
        return total;
    }



    public void tampilkanStruk() {
        System.out.println("Nomor Pesanan: " + nomorPesanan);
        System.out.println("Detail Pesanan:");
        for (DetailPesanan detail : detailPesananList) {
            System.out.println("- " + detail.getNama() + " x" + detail.getJumlah() + " = " + detail.hitungSubtotal());
        }
        System.out.println("Total: " + hitungsubtotal());
    }

}
