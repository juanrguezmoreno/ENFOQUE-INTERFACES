/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package interfaces;

import interfaces.Alquiler;
import java.io.*;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class ReportService {

   public void generarCSV(List<Alquiler> ultimoResultado, String ruta) {
        
    }

   
    

    public File generarCSV(List<Alquiler> alquileres, File destino) throws IOException {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(destino))) {
            bw.write("Expediente;FechaEntrada;Meses;Estado;Cliente;ViviendaRef;Ubicacion;PrecioMensual"); 
            bw.newLine();

            for (Alquiler a : alquileres) {
                bw.write(a.getExpediente() + ";"
                        + a.getFechaEntrada().format(fmt) + ";"
                        + a.getMesesEstimados() + ";"
                        + a.getEstadoCobro() + ";"
                        + a.getCliente().getNombre() + ";"
                        + a.getVivienda().getReferencia() + ";"
                        + a.getVivienda().getUbicacion() + ";"
                        + a.getVivienda().getPrecioMensual());
                bw.newLine();
            }
        }
        return destino;
    }
}