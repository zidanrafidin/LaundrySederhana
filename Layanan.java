// Abstract Class: Induk dari semua jenis layanan laundry
public abstract class Layanan {
    private String kode;
    private String nama;
    private double harga;

    public Layanan(String kode, String nama, double harga) {
        this.kode = kode;
        this.nama = nama;
        setHarga(harga);
    }

    public String getKode() {
        return kode;
    }

    public String getNama() {
        return nama;
    }

    public double getHarga() {
        return harga;
    }

    public void setHarga(double harga) {
        if (harga >= 0) {
            this.harga = harga;
        }
    }

    // Abstract method: wajib diisi oleh subclass (Polymorphism)
    public abstract double hitungBiaya(double jumlah);
    public abstract String getSatuan();
}
