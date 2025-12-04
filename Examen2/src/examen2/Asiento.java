/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package examen2;

/**
 *
 * @author lcast
 */
public class Asiento {
    private String Codigo;
    private String Clase;
    private double PrecioBase;
    private double PrecioFinal;
    private String Estado; 
    private Pasajeros Pasajero;

    public Asiento(String codigo, String clase, double precioBase) {
        this.Codigo = codigo;
        this.Clase = clase;
        this.PrecioBase = precioBase;
        this.PrecioFinal = 0;
        this.Estado = "Libre";
        this.Pasajero = null;
    }

    public String getCodigo() {
        return Codigo;
    }

    public String getClase() {
        return Clase;
    }

    public double getPrecioBase() {
        return PrecioBase;
    }

    public double getPrecioFinal() {
        return PrecioFinal;
    }

    public String getEstado() {
        return Estado;
    }

    public Pasajeros getPasajero() {
        return Pasajero;
    }

    public void ocuparAsiento(Pasajeros pasajero, double precioFinal) {
        this.Pasajero = pasajero;
        this.PrecioFinal = precioFinal;
        this.Estado = "Ocupado";
    }

    public void liberarAsiento() {
        this.Pasajero = null;
        this.PrecioFinal = 0;
        this.Estado = "Libre";
    }
}
