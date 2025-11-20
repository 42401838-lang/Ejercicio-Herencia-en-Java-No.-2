package testproducto;


import testproducto.Producto;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * Juana Alexandra Contreras Mendez 19//11/2025
 */
public class ProductoRefrigerado extends Producto {
    // Atributo específico de esta subclase
    private String codigoOrganismo;

    // Constructor que llama al constructor de la superclase con 'super'
    public ProductoRefrigerado(String claveProducto, String nombreProducto, String fechaCaducidad,
                               int numeroLote, double precioVenta, String codigoOrganismo) {
        super(claveProducto, nombreProducto, fechaCaducidad, numeroLote, precioVenta);
        this.codigoOrganismo = codigoOrganismo;
    }

    // Getters y setters
    public String getCodigoOrganismo() {
        return codigoOrganismo;
    }

    public void setCodigoOrganismo(String codigoOrganismo) {
        this.codigoOrganismo = codigoOrganismo;
    }

    // Método toString con formato detallado
    @Override
    public String toString() {
        return String.format(
            "%s: %s%n%s: %s%n%s: %s%n%s: %d%n%s: %.2f%n%s: %s",
            "Clave del producto", getClaveProducto(),
            "Descripcion", getNombreProducto(),
            "Fecha de caducidad", getFechaCaducidad(),
            "Numero de lote", getNumeroLote(),
            "Precio de venta", getPrecioVenta(),
            "Codigo del organismo", codigoOrganismo);
    }
}