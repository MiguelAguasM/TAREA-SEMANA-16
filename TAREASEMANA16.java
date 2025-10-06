/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tarea.semana.pkg16;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
/**
 *
 * @author miguelaguas
 */
public class TAREASEMANA16 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //Nombre del archivo que se va a crear
        String nombreArchivo = "mis_notas.txt";

        try {
            //Se crea el FileWriter y PrintWriter para escribir en el archivo
            FileWriter archivo = new FileWriter(nombreArchivo);
            PrintWriter escritor = new PrintWriter(archivo);

            //Se escribe tres líneas de texto, el cual se va a escribir en el archivo mis_notas.txt
            escritor.println("Esta semana aprendí a manejar archivos de texto en Java.");
            escritor.println("La vida universitaria representa una etapa de crecimiento, no solo académico sino también personal.");
            escritor.println("Reflexionar sobre lo aprendido nos permite reconocer cuánto hemos avanzado y qué aspectos debemos seguir fortaleciendo.");

            //Se cierra escritor
            escritor.close();

            System.out.println("Archivo creado correctamente.\n");
            
            //Mensaje si existe algun problena o error al escribir el archivo
        } catch (IOException e) {
            System.out.println("Ocurrio un error al escribir el archivo: " + e.getMessage());
        }

        // Lectura del archivo  //
        try {
            //Creo un BufferedReader para leer el contenido del archivo
            BufferedReader lector = new BufferedReader(new FileReader(nombreArchivo));

            String linea;
            System.out.println("Contenido del archivo mis_notas.txt:\n");

            //Lee linea por linea todo el texto del archivo
            while ((linea = lector.readLine()) != null) {
                System.out.println("Nota: " + linea);
            }

            //Se cierra el lector
            lector.close();
            
            //Mensaje por si ocurre un problema o error al leer el archivo
        } catch (IOException e) {
            System.out.println("Ocurrio un error al leer el archivo: " + e.getMessage());
        }
    }
}
