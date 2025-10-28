package ParfumLokal;

// File: ParfumLokal.Parfum.java
public class Parfum extends Product implements ProductOperasi {
    public static final double TAX_RATE = 0.1;
    public double rating;        // rating
    public String jenis;        // jenis

    public Parfum(PerfumeInfo perfumeInfo) {
        super(perfumeInfo.namaParfum(), perfumeInfo.brand(), perfumeInfo.harga(), perfumeInfo.stok());
        this.rating = perfumeInfo.rating();
        this.jenis = perfumeInfo.jenis();
    }

    // Method untuk display info parfum
    @Override
    public void displayInfo() {
        System.out.println("=== INFO PARFUM ===");
        System.out.println("Nama Parfum: " + namaParfum);
        System.out.println("Brand: " + brand);
        System.out.println("Harga: Rp " + harga);
        System.out.println("Stok: " + stok);
        System.out.println("Rating: " + rating);
        System.out.println("Jenis: " + jenis);
        System.out.println("Harga setelah pajak: Rp " + calculateFinal());
    }
    private double calculateFinal(){
        return harga + (harga * TAX_RATE);
    }

    // Method untuk check stok
    @Override
    public void checkStock() {
        if (stok > 10) {
            System.out.println("Stok banyak: " + stok + " botol");
        } else if (stok > 0) {
            System.out.println("Stok menipis: " + stok + " botol");
        } else {
            System.out.println("Stok habis");
        }
    }

    // Method untuk update stok
    @Override
    public void updateStock(int j) {
        stok += j;
        System.out.println("Stok berhasil diupdate");
        System.out.println("Stok sekarang: " + stok + " botol");
    }

    // Method untuk display info lengkap
    public void displayFullinfo() {
        System.out.println("=== INFO LENGKAP PARFUM ===");
        displayInfo();
        checkStock();
        System.out.println("Kategori: " + getCategory());
        System.out.println("Status: " + getStatus());
    }

    // Method untuk get kategori
    @Override
    public String getCategory() {
        if (rating >= 4.5) return "Premium Luxury";
        else if (rating >= 4.0) return "Standar Quality";
        else if (rating >= 3.0) return "Ekonomi";
        else return "Basic";
    }

    /* Method untuk get status
    Parfum tersedia atau stok udah habis
     */
    @Override
    public String getStatus() {
        if (stok > 20) return "Tersedia Banyak";
        else if (stok > 5) return "Tersedia";
        else if (stok > 0) return "Hampir Habis";
        else return "Kosong";
    }

    // Method untuk apply diskon
    public void applyDiscount() {
        double diskon = harga * 0.05;
        double hargaSetelahDiskon = harga - diskon;
        System.out.println("Diskon 5% diterapkan!");
        System.out.println("Harga asli: Rp " + harga);
        System.out.println("Diskon: Rp " + diskon);
        System.out.println("Harga setelah diskon: Rp " + hargaSetelahDiskon);
    }

    // Class dalam main yang akan dihapus saat move method

}
