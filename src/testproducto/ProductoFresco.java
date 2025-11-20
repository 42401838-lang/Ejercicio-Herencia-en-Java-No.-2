/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package testproducto;

/**
 *
 * Juana Alexandra Contreras Mendez 19/11/2025
 */
// Declaramos que ProductoFresco es una subclase de Producto
public class ProductoFresco extends Producto {

    // Atributos específicos de ProductoFresco
    private String fechaEnvasado;
    private String lugarOrigen;

    // Constructor que recibe todos los atributos, incluyendo los heredados
    public ProductoFresco(String claveProducto, String nombreProducto, String fechaCaducidad,
            int numeroLote, double precioVenta,
            String fechaEnvasado, String lugarOrigen) {
        // Llama al constructor de la superclase Producto
        super(claveProducto, nombreProducto, fechaCaducidad, numeroLote, precioVenta);

        // Inicializa los atributos propios de ProductoFresco
        this.fechaEnvasado = fechaEnvasado;
        this.lugarOrigen = lugarOrigen;
    }

    // Getters y setters para los nuevos atributos
    public String getFechaEnvasado() {
        return fechaEnvasado;
    }

    public void setFechaEnvasado(String fechaEnvasado) {
        this.fechaEnvasado = fechaEnvasado;
    }

    public String getLugarOrigen() {
        return lugarOrigen;
    }

    public void setLugarOrigen(String lugarOrigen) {
        this.lugarOrigen = lugarOrigen;
    }

    // Sobrescribe el método toString para incluir los nuevos datos
    @Override
    public String toString() {
        return String.format(
                "%s: %s%n%s: %s%n%s: %s%n%s: %d%n%s: %.2f%n%s: %s%n%s: %s",
                "Clave del producto", getClaveProducto(),
                "Descripcion", getNombreProducto(),
                "Fecha de caducidad", getFechaCaducidad(),
                "Numero de lote", getNumeroLote(),
                "Precio de venta", getPrecioVenta(),
                "Fecha de envasado", fechaEnvasado,
                "Lugar de origen", lugarOrigen);
    }
}
