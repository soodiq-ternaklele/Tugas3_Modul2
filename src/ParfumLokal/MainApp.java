package ParfumLokal;

public class MainApp {
    // MAIN METHOD - akan dipindahkan ke ParfumLokal.MainApp
    public static void main(String[] args) {
        Parfum parfum1 = new Parfum(new PerfumeInfo("Rose Elegance", "Chanel", 250000, 25, 4.7, "Eau de Parfum"));
        Parfum parfum2 = new Parfum(new PerfumeInfo("Ocean Breeze", "Violet", 180000, 8, 4.2, "Eau de Toilette"));



        System.out.println("=== SISTEM PENJUALAN PARFUM ===");
        parfum1.displayFullinfo();
        System.out.println();

        parfum2.displayFullinfo();
        System.out.println();

        // Test update stok
        parfum1.checkStock();
        parfum1.updateStock(-5);
        System.out.println();

        // Test apply diskon
        parfum1.applyDiscount();
        System.out.println();

        /*Test transaksi
        */

        System.out.println("\n=== INFO TERUPDATE ===");
        parfum1.displayInfo();
    }
}
