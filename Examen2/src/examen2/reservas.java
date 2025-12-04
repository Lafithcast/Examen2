/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package examen2;

import javax.swing.JOptionPane;

/**
 *
 * @author lcast
 */
public class reservas {
    private Asiento[][] asientos;

    public reservas() {
        asientos = new Asiento[5][4];
        precargarAsientos();
    }

    private void precargarAsientos() {
        String claseAsiento;
        double precio;

        for (int i = 0; i < asientos.length; i++) {
            for (int j = 0; j < asientos[i].length; j++) {

                String codigo = (i + 1) + "" + (char) ('A' + j);

                if (i == 0) {
                    claseAsiento = "Primera Clase";
                    precio = 500;
                } else if (i == 1 || i == 2) {
                    claseAsiento = "Business";
                    precio = 350;
                } else {
                    claseAsiento = "Económica";
                    precio = 200;
                }

                asientos[i][j] = new Asiento(codigo, claseAsiento, precio);
            }
        }
    }

    public void Menu() {
        int opcion = 0;

        while (opcion != 6) {
            String dato = JOptionPane.showInputDialog(
                    "---RESERVAS---\n" +
                    "1. Mostrar mapa del avión\n" +
                    "2. Reservar asiento\n" +
                    "3. Reservar asiento (cliente frecuente)\n" +
                    "4. Liberar asiento\n" +
                    "5. Resumen del vuelo\n" +
                    "6. Salir\n" +
                    "Elija una opción:"
            );

            if (dato == null) {
                return;
            }

            opcion = Integer.parseInt(dato);

            if (opcion == 1) {
                Mapa();
            } else if (opcion == 2) {
                ReservarAsiento(false);
            } else if (opcion == 3) {
                ReservarAsiento(true);
            } else if (opcion == 4) {
                liberarAsiento();
            } else if (opcion == 5) {
                mostrarResumen();
            }
        }
    }

    private void Mapa() {
        String texto = "VUELO CR-909\n\n";

        for (int i = 0; i < asientos.length; i++) {
            texto += "Fila " + (i + 1) + "\n";

            for (int j = 0; j < asientos[i].length; j++) {
                Asiento a = asientos[i][j];

                texto += a.getCodigo() + " - " + a.getClase() + " - " + a.getEstado();

                if (a.getEstado().compareTo("Ocupado") == 0) {
                    texto += " (" + a.getPasajero().getNombreCompleto() + ")";
                }

                texto += "\n";
            }

            texto += "\n";
        }

        JOptionPane.showMessageDialog(null, texto);
    }

    private void ReservarAsiento(boolean descuento) {
        String codigo = JOptionPane.showInputDialog("Digite el código del asiento de la siguiente forma:\n"
                + "Fila 1(Primera clase)\n"
                + "Fila 2-3 (Clase Business)\n"
                + "Fila 4-5(Clase economica)\n"
                + "Asientos A,B,C,D");

        if (codigo == null) {
            return;
        }

        Asiento asiento = buscarAsiento(codigo);

        if (asiento == null) {
            JOptionPane.showMessageDialog(null, "Código invalido, por favor use un codifo correcto (Ejemplo: 2A.");
            return;
        }

        if (asiento.getEstado().compareTo("Ocupado") == 0) {
            JOptionPane.showMessageDialog(null, "Ese asiento ya está ocupado.");
            return;
        }

        String nombre = JOptionPane.showInputDialog("Nombre completo: ");
        String pasaporte = JOptionPane.showInputDialog("Pasaporte: ");
        String nacionalidad = JOptionPane.showInputDialog("Nacionalidad: ");

        Pasajeros pasajero = new Pasajeros(nombre, pasaporte, nacionalidad);

        double precio = asiento.getPrecioBase();

        if (descuento) {
            precio = precio * 0.80;
        }

        asiento.ocuparAsiento(pasajero, precio);

        JOptionPane.showMessageDialog(null, "Reservado con un costo de: " + precio);
    }

    private Asiento buscarAsiento(String codigo) {
        for (int i = 0; i < asientos.length; i++) {
            for (int j = 0; j < asientos[i].length; j++) {

                if (asientos[i][j] != null) {
                    if (asientos[i][j].getCodigo() != null) {

                        if (asientos[i][j].getCodigo().compareTo(codigo) == 0) {
                            return asientos[i][j];
                        }
                    }
                }
            }
        }
        return null;
    }

    private void liberarAsiento() {
        String codigo = JOptionPane.showInputDialog("Código del asiento a liberar:");

        if (codigo == null) {
            return;
        }

        Asiento asiento = buscarAsiento(codigo);

        if (asiento == null) {
            JOptionPane.showMessageDialog(null, "Código incorrecto.");
            return;
        }

        if (asiento.getEstado().compareTo("Libre") == 0) {
            JOptionPane.showMessageDialog(null, "Ese asiento está libre.");
            return;
        }

        asiento.liberarAsiento();
        JOptionPane.showMessageDialog(null, "Asiento liberado con éxito.");
    }

    private void mostrarResumen() {
        int ocupados = 0;
        double total = 0;

        for (int i = 0; i < asientos.length; i++) {
            for (int j = 0; j < asientos[i].length; j++) {
                if (asientos[i][j].getEstado().compareTo("Ocupado") == 0) {
                    ocupados++;
                    total += asientos[i][j].getPrecioFinal();
                }
            }
        }

        int totalAsientos = asientos.length * asientos[0].length;
        int libres = totalAsientos - ocupados;

        String texto = "RESUMEN DEL VUELO\n"
                + "Asientos ocupados: " + ocupados + "\n"
                + "Asientos libres: " + libres + "\n"
                + "Total: " + total;

        JOptionPane.showMessageDialog(null, texto);
    }
}
