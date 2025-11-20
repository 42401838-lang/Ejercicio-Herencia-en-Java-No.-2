/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package testproducto;

/**
 *
 * Juana Alexandra Contreras Mendez 19/11/2025
 */
public class Producto {

    //Creacion del constructor 
    private String claveProducto;
    private String nombreProducto;
    private String fechaCaducidad;
    private int numeroLote;
    private double precioVenta;

    // Constructor con cinco argumentos
    public Producto(String claveProducto, String nombreProducto, String fechaCaducidad, int numeroLote, double precioVenta) {

        //valida el dato de entrada del precio, el cual debe ser mayor que 0.
        if (precioVenta <= 0.0) {
            throw new IllegalArgumentException("El precio de venta debe ser > 0.0");
        }
        this.claveProducto = claveProducto;
        this.nombreProducto = nombreProducto;
        this.fechaCaducidad = fechaCaducidad;
        this.numeroLote = numeroLote;
        this.precioVenta = precioVenta;
    }

    // Getters y Setters 
    /**
     * @return the claveProducto
     */
    public String getClaveProducto() {
        return claveProducto;
    }

    /**
     * @param claveProducto the claveProducto to set
     */
    public void setClaveProducto(String claveProducto) {
        this.claveProducto = claveProducto;
    }

    /**
     * @return the nombreProducto
     */
    public String getNombreProducto() {
        return nombreProducto;
    }

    /**
     * @param nombreProducto the nombreProducto to set
     */
    public void setNombreProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    /**
     * @return the fechaCaducidad
     */
    public String getFechaCaducidad() {
        return fechaCaducidad;
    }

    /**
     * @param fechaCaducidad the fechaCaducidad to set
     */
    public void setFechaCaducidad(String fechaCaducidad) {
        this.fechaCaducidad = fechaCaducidad;
    }

    /**
     * @return the numeroLote
     */
    public int getNumeroLote() {
        return numeroLote;
    }

    /**
     * @param numeroLote the numeroLote to set
     */
    public void setNumeroLote(int numeroLote) {
        this.numeroLote = numeroLote;
    }

    /**
     * @return the precioVenta
     */
    public double getPrecioVenta() {
        return precioVenta;
    }

    /**
     * @param precioVenta the precioVenta to set
     */
    public void setPrecioVenta(double precioVenta) {
        this.precioVenta = precioVenta;
    }

    @Override
    public String toString() {
        return String.format("%s: %s%n%s: %s%n%s: %s%n%s: %d%n%s: %.2f",
                "Clave del producto", claveProducto,
                "Descripcion", nombreProducto,
                "Fecha de caducidad", fechaCaducidad,
                "Numero de lote", numeroLote,
                "Precio de venta", precioVenta);
    }

}
