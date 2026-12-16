// Interface 1: Kontrak untuk metode pembayaran (Strategy Pattern)
public interface MetodePembayaran {
    boolean bayar(double total);
    String getNamaMetode();
}
