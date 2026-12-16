// Inheritance 1: LayananKiloan mewarisi Layanan
public class LayananKiloan extends Layanan {
    public LayananKiloan(String kode, String nama, double hargaPerKg) {
        super(kode, nama, hargaPerKg);
    }

    @Override
    public double hitungBiaya(double berat) {
        // Minimal hitung 1 kg jika berat kurang dari 1 kg
        if (berat < 1) {
            berat = 1;
        }
        return berat * getHarga();
    }

    @Override
    public String getSatuan() {
        return "kg";
    }
}
