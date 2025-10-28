package ParfumLokal;

public abstract class Product {
    public String namaParfum;        // nama parfum
    public String brand;        // brand
    public double harga;        // harga
    public int stok;           // stok

    public Product(String namaParfum, String brand, double harga, int stok) {
        this.namaParfum = namaParfum;
        this.brand = brand;
        this.harga = harga;
        this.stok = stok;
    }

    // Method untuk display info parfum
    public abstract void displayInfo();
}
