# UML Class Diagram - LaundrySederhana

```mermaid
classDiagram
    direction LR
    class Pelanggan {
        -String id
        -String nama
        -String noHp
        +Pelanggan(id, nama, noHp)
        +getId() String
        +getNama() String
        +setNama(nama) void
        +getNoHp() String
        +setNoHp(noHp) void
    }

    class Layanan {
        <<abstract>>
        -String kode
        -String nama
        -double harga
        +Layanan(kode, nama, harga)
        +getKode() String
        +getNama() String
        +getHarga() double
        +setHarga(harga) void
        +hitungBiaya(jumlah)* double
        +getSatuan()* String
    }

    class LayananKiloan {
        +LayananKiloan(kode, nama, hargaPerKg)
        +hitungBiaya(berat) double
        +getSatuan() String
    }

    class LayananSatuan {
        -double biayaLipatKhusus
        +LayananSatuan(kode, nama, hargaPerPcs, biayaLipatKhusus)
        +hitungBiaya(jumlahPcs) double
        +getSatuan() String
    }

    class ItemOrder {
        -Layanan layanan
        -double jumlah
        +ItemOrder(layanan, jumlah)
        +getLayanan() Layanan
        +getJumlah() double
        +setJumlah(jumlah) void
        +hitungSubtotal() double
    }

    class OrderLaundry {
        -String kodeOrder
        -Pelanggan pelanggan
        -ArrayList~ItemOrder~ daftarItem
        -String status
        -boolean lunas
        -MetodePembayaran metodeBayar
        +OrderLaundry(kodeOrder, pelanggan)
        +getKodeOrder() String
        +getPelanggan() Pelanggan
        +getStatus() String
        +setStatus(status) void
        +isLunas() boolean
        +tambahItem(item) void
        +hitungTotal() double
        +prosesBayar(metode) boolean
        +cetakStruk() void
    }

    class MetodePembayaran {
        <<interface>>
        +bayar(total) boolean
        +getNamaMetode() String
    }

    class BayarTunai {
        -double uangBayar
        +BayarTunai(uangBayar)
        +bayar(total) boolean
        +getNamaMetode() String
    }

    class BayarQRIS {
        -String kodeRef
        +BayarQRIS(kodeRef)
        +bayar(total) boolean
        +getNamaMetode() String
    }

    class Notifikasi {
        <<interface>>
        +kirim(pelanggan, pesan) void
    }

    class NotifikasiKonsol {
        +kirim(pelanggan, pesan) void
    }

    class LaundryManager {
        -ArrayList~Pelanggan~ daftarPelanggan
        -ArrayList~Layanan~ daftarLayanan
        -ArrayList~OrderLaundry~ daftarOrder
        -Notifikasi notifikasi
        +LaundryManager(notifikasi)
        +tambahPelanggan(p) void
        +tambahLayanan(l) void
        +cariPelanggan(id) Pelanggan
        +cariLayanan(kode) Layanan
        +tampilkanPelanggan() void
        +tampilkanLayanan() void
        +buatOrder(p) OrderLaundry
        +cariOrder(kode) OrderLaundry
        +tampilkanOrder() void
        +ubahStatus(kodeOrder, statusBaru) void
        +bayarOrder(kodeOrder, metode) void
        +getJumlahPelanggan() int
    }

    class Main {
        +main(args) void
    }

    Layanan <|-- LayananKiloan : Inheritance
    Layanan <|-- LayananSatuan : Inheritance

    MetodePembayaran <|.. BayarTunai : Realization
    MetodePembayaran <|.. BayarQRIS : Realization
    Notifikasi <|.. NotifikasiKonsol : Realization

    OrderLaundry *-- ItemOrder : Composition
    ItemOrder --> Layanan : Association
    OrderLaundry o-- Pelanggan : Aggregation
    OrderLaundry --> MetodePembayaran : Association

    LaundryManager o-- Pelanggan : Aggregation
    LaundryManager o-- Layanan : Aggregation
    LaundryManager o-- OrderLaundry : Aggregation
    LaundryManager --> Notifikasi : Association
    Notifikasi ..> Pelanggan : Dependency
    Main ..> LaundryManager : Dependency
```
