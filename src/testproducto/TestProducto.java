/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package testproducto;

/**
 *
 * Juana Alexandra Contreras Mendez 19/11/2025
 */
public class TestProducto {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Prueba de la superclase
        Producto miProducto = new Producto("7432938", "abc", "23/10/2025", 1, 2500);
        // Imprimiendo los datos de prueba de la superclase
        System.out.println("Prueba de la superclase:\n" + miProducto.toString());

        // Prueba de la subclase ProductoFresco
        ProductoFresco productoFresco = new ProductoFresco("2839283", "Tilapia", "19/11/2025", 1, 180.23, "20/11/2025", "China");
        // Imprimiendo los datos del producto Fresco
        System.out.println("\nDatos del producto fresco:\n" + productoFresco.toString());
        
        // Prueba de ProductoCongelado
        ProductoCongelado productoCongelado = new ProductoCongelado("9283746", "Helado", "01/01/2026", 3, 60.00, -18.0);
        // Imprimiendo los datos del producto congelado
        System.out.println("\nDatos del producto congelado:\n" + productoCongelado.toString());

        // Prueba de ProductoRefrigerado
        ProductoRefrigerado productoRefrigerado = new ProductoRefrigerado("3847382", "Yogurt", "15/12/2025", 2, 45.50, "ORG-123");
        // Imprimiendo los datos del producto Refrigerado
        System.out.println("\nDatos del producto refrigerado:\n" + productoRefrigerado.toString());

    }
}