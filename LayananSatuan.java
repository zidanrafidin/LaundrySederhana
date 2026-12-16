// Inheritance 2: LayananSatuan mewarisi Layanan
public class LayananSatuan extends Layanan {
    private double biayaLipatKhusus;

    public LayananSatuan(String kode, String nama, double hargaPerPcs, double biayaLipatKhusus) {
        super(kode, nama, hargaPerPcs);
        this.biayaLipatKhusus = biayaLipatKhusus;
    }

    @Override
    public double hitungBiaya(double jumlahPcs) {
        return jumlahPcs * (getHarga() + biayaLipatKhusus);
    }

    @Override
    public String getSatuan() {
        return "pcs";
    }
}
