package ParfumLokal;

public interface ProductOperasi {
    // Method untuk display info parfum
    void displayInfo();

    // Method untuk check stok
    void checkStock();

    // Method untuk update stok
    void updateStock(int j);

    // Method untuk get kategori
    String getCategory();

    // Method untuk get status
    String getStatus();
}
