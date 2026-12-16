import java.util.ArrayList;

// Class OrderLaundry: menyimpan 1 transaksi laundry (Composition & Aggregation)
public class OrderLaundry {
    private String kodeOrder;
    private Pelanggan pelanggan;
    private ArrayList<ItemOrder> daftarItem;
    private String status;
    private boolean lunas;
    private MetodePembayaran metodeBayar;

    public OrderLaundry(String kodeOrder, Pelanggan pelanggan) {
        this.kodeOrder = kodeOrder;
        this.pelanggan = pelanggan;
        this.daftarItem = new ArrayList<ItemOrder>();
        this.status = "DITERIMA";
        this.lunas = false;
    }

    public String getKodeOrder() {
        return kodeOrder;
    }

    public Pelanggan getPelanggan() {
        return pelanggan;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public boolean isLunas() {
        return lunas;
    }

    public void tambahItem(ItemOrder item) {
        daftarItem.add(item);
    }

    public double hitungTotal() {
        double total = 0;
        for (int i = 0; i < daftarItem.size(); i++) {
            total += daftarItem.get(i).hitungSubtotal();
        }
        return total;
    }

    // Dynamic Dispatch: memanggil metode.bayar() sesuai objek Tunai atau QRIS
    public boolean prosesBayar(MetodePembayaran metode) {
        if (lunas) {
            System.out.println("Order ini sudah lunas.");
            return false;
        }
        double total = hitungTotal();
        if (metode.bayar(total)) {
            this.metodeBayar = metode;
            this.lunas = true;
            this.status = "SELESAI";
            return true;
        }
        return false;
    }

    public void cetakStruk() {
        System.out.println("\n=== STRUK LAUNDRY (" + kodeOrder + ") ===");
        System.out.println("Pelanggan : " + pelanggan.getNama() + " (" + pelanggan.getNoHp() + ")");
        System.out.println("Status    : " + status);
        for (int i = 0; i < daftarItem.size(); i++) {
            ItemOrder item = daftarItem.get(i);
            System.out.println("- " + item.getLayanan().getNama()
                    + " (" + item.getJumlah() + " " + item.getLayanan().getSatuan()
                    + ") = Rp " + (int) item.hitungSubtotal());
        }
        System.out.println("Total     : Rp " + (int) hitungTotal());
        if (lunas) {
            System.out.println("Bayar     : LUNAS (" + metodeBayar.getNamaMetode() + ")");
        } else {
            System.out.println("Bayar     : BELUM BAYAR");
        }
        System.out.println("=================================");
    }
}
