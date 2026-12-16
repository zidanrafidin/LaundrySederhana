import java.util.ArrayList;

// Class LaundryManager: mengelola Collection (ArrayList) dan 3 alur bisnis utama
public class LaundryManager {
    private ArrayList<Pelanggan> daftarPelanggan = new ArrayList<Pelanggan>();
    private ArrayList<Layanan> daftarLayanan = new ArrayList<Layanan>();
    private ArrayList<OrderLaundry> daftarOrder = new ArrayList<OrderLaundry>();
    private Notifikasi notifikasi;

    public LaundryManager(Notifikasi notifikasi) {
        this.notifikasi = notifikasi;
    }

    // --- Alur 1: Kelola Pelanggan & Layanan ---
    public void tambahPelanggan(Pelanggan p) {
        daftarPelanggan.add(p);
    }

    public void tambahLayanan(Layanan l) {
        daftarLayanan.add(l);
    }

    public Pelanggan cariPelanggan(String id) {
        for (int i = 0; i < daftarPelanggan.size(); i++) {
            if (daftarPelanggan.get(i).getId().equalsIgnoreCase(id)) {
                return daftarPelanggan.get(i);
            }
        }
        return null;
    }

    public Layanan cariLayanan(String kode) {
        for (int i = 0; i < daftarLayanan.size(); i++) {
            if (daftarLayanan.get(i).getKode().equalsIgnoreCase(kode)) {
                return daftarLayanan.get(i);
            }
        }
        return null;
    }

    public void tampilkanPelanggan() {
        System.out.println("\n-- Daftar Pelanggan --");
        for (int i = 0; i < daftarPelanggan.size(); i++) {
            Pelanggan p = daftarPelanggan.get(i);
            System.out.println(p.getId() + " | " + p.getNama() + " | " + p.getNoHp());
        }
    }

    public void tampilkanLayanan() {
        System.out.println("\n-- Daftar Layanan --");
        for (int i = 0; i < daftarLayanan.size(); i++) {
            Layanan l = daftarLayanan.get(i);
            System.out.println(l.getKode() + " | " + l.getNama() + " | Rp " + (int) l.getHarga() + "/" + l.getSatuan());
        }
    }

    // --- Alur 2: Buat Order Laundry ---
    public OrderLaundry buatOrder(Pelanggan p) {
        String kode = "ORD-" + (daftarOrder.size() + 1);
        OrderLaundry order = new OrderLaundry(kode, p);
        daftarOrder.add(order);
        return order;
    }

    public OrderLaundry cariOrder(String kode) {
        for (int i = 0; i < daftarOrder.size(); i++) {
            if (daftarOrder.get(i).getKodeOrder().equalsIgnoreCase(kode)) {
                return daftarOrder.get(i);
            }
        }
        return null;
    }

    public void tampilkanOrder() {
        System.out.println("\n-- Daftar Order --");
        for (int i = 0; i < daftarOrder.size(); i++) {
            OrderLaundry o = daftarOrder.get(i);
            String ket = o.isLunas() ? "LUNAS" : "BELUM BAYAR";
            System.out.println(o.getKodeOrder() + " | " + o.getPelanggan().getNama()
                    + " | " + o.getStatus() + " | Rp " + (int) o.hitungTotal() + " | " + ket);
        }
    }

    // --- Alur 3: Update Status + Notifikasi & Pembayaran ---
    public void ubahStatus(String kodeOrder, String statusBaru) {
        OrderLaundry order = cariOrder(kodeOrder);
        if (order == null) {
            System.out.println("Order tidak ditemukan.");
            return;
        }
        order.setStatus(statusBaru);
        System.out.println("Status " + kodeOrder + " diubah menjadi " + statusBaru);

        if (statusBaru.equalsIgnoreCase("SIAP_DIAMBIL")) {
            notifikasi.kirim(order.getPelanggan(), "Cucian " + kodeOrder + " sudah SIAP DIAMBIL.");
        }
    }

    public void bayarOrder(String kodeOrder, MetodePembayaran metode) {
        OrderLaundry order = cariOrder(kodeOrder);
        if (order == null) {
            System.out.println("Order tidak ditemukan.");
            return;
        }
        if (order.prosesBayar(metode)) {
            order.cetakStruk();
            notifikasi.kirim(order.getPelanggan(), "Pembayaran " + kodeOrder + " sudah LUNAS.");
        }
    }

    public int getJumlahPelanggan() {
        return daftarPelanggan.size();
    }
}
