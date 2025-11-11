/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package server;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.net.ServerSocket;
import java.net.Socket;

/**
 *
 * @author fer_g
 */
public class Server {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        try {
            //Se crea un objeto server socket que especifica
            //que se pondra a la escucha en el puerto 6013
            ServerSocket sock = new ServerSocket(6013);
            
            //Escucha para detectar conexiones
            //Si la condicion que le sigue es verdadera entonces
            //Sigue iterando
            while(true) {
                //El servidor se bloquea en el metodo accept()
                //esperando a que un cliente solicite una conexion
                //socket que el servidor puede usar para comunicarse
                //con el cliente
                Socket client = sock.accept();
                
                //El servidor crea un objeto printwriter
                //que usara para comunicarse con el cliente
                //mediante este objeto el servidor escribira en el
                //socket mediante los metodos print o println
                //stream es una secuencia de datos
                PrintWriter pout = new
                    PrintWriter(client.getOutputStream(), true);
                
                //Escribir la fecha en el socket
                pout.println(new java.util.Date().toString() + "Funciona, creo");
                
                //cerrar el socket de conexion con el cliente y reanudar
                //la escucha para detectar conexiones
                client.close();
            }
        } catch (IOException ex) {
            Logger.getLogger(Server.class.getName()).log(Level.SEVERE, null, ex);
        } 
    }
    
}
