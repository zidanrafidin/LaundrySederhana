// ItemOrder: 1 baris layanan di dalam order (Association ke Layanan)
public class ItemOrder {
    private Layanan layanan;
    private double jumlah;

    public ItemOrder(Layanan layanan, double jumlah) {
        this.layanan = layanan;
        setJumlah(jumlah);
    }

    public Layanan getLayanan() {
        return layanan;
    }

    public double getJumlah() {
        return jumlah;
    }

    public void setJumlah(double jumlah) {
        if (jumlah > 0) {
            this.jumlah = jumlah;
        } else {
            this.jumlah = 1;
        }
    }

    // Dynamic Dispatch: otomatis memanggil hitungBiaya() milik Kiloan atau Satuan
    public double hitungSubtotal() {
        return layanan.hitungBiaya(jumlah);
    }
}
