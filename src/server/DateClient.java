/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.Socket;


/**
 *
 * @author fer_g
 */
public class DateClient {
    
    public static void main(String[] args) {
        try {
            Socket sock = new Socket("10.10.13.183", 6013);
            
            //Recibe los datos del servidor
            InputStream in = sock.getInputStream();
            
            //Leer del texto de una secucia de entrada como
            //un archivo o una entrada del tipo inputstream
            //almacenado en un buffer
            BufferedReader bin = new BufferedReader
                    (new InputStreamReader(in));
            
            //lee el dato desde el socket
            String line;
            while ( (line = bin.readLine()) != null) {
                System.out.println(line);
            }
            
            //cerramos la conexion
            //escuchar para detectar conexiones
            sock.close();
        } catch (IOException ex) {
            System.err.println(ex);
        }
    }
}
