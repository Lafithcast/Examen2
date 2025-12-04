/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package examen2;

/**
 *
 * @author lcast
 */
public class Pasajeros {
    private String NombreCompleto;
    private String Pasaporte;
    private String Nacionalidad;

    public Pasajeros(String nombreCompleto, String pasaporte, String nacionalidad) {
        this.NombreCompleto = nombreCompleto;
        this.Pasaporte = pasaporte;
        this.Nacionalidad = nacionalidad;
    }

    public String getNombreCompleto() {
        return NombreCompleto;
    }

    public String getPasaporte() {
        return Pasaporte;
    }

    public String getNacionalidad() {
        return Nacionalidad;
    }
}
