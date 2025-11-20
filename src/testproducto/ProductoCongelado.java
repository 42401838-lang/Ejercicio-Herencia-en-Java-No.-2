/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package testproducto;

/**
 *
 * Juana Alexandra Contreras Mendez 19/11/2025
 */
public class ProductoCongelado extends Producto {

    // Atributo especifico de esta subclase
    private double temperaturaRecomendada;

    // Constructor que llama al constructor de la superclase con 'super'
    public ProductoCongelado(String claveProducto, String nombreProducto, String fechaCaducidad,
            int numeroLote, double precioVenta, double temperaturaRecomendada) {
        super(claveProducto, nombreProducto, fechaCaducidad, numeroLote, precioVenta);
        this.temperaturaRecomendada = temperaturaRecomendada;
    }

    // Getters y setters
    public double getTemperaturaRecomendada() {
        return temperaturaRecomendada;
    }

    public void setTemperaturaRecomendada(double temperaturaRecomendada) {
        this.temperaturaRecomendada = temperaturaRecomendada;
    }

    // Método toString 
    @Override
    public String toString() {
        return String.format(
                "%s: %s%n%s: %s%n%s: %s%n%s: %d%n%s: %.2f%n%s: %.2fC",
                "Clave del producto", getClaveProducto(),
                "Descripcion", getNombreProducto(),
                "Fecha de caducidad", getFechaCaducidad(),
                "Numero de lote", getNumeroLote(),
                "Precio de venta", getPrecioVenta(),
                "Temperatura recomendada", temperaturaRecomendada);
    }
}
