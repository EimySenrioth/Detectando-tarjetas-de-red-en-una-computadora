/* Detectar si un host esta encendido y hay comunicación con el */
package TCP;

import java.io.*;
import java.net.*;

public class Ping_8 {
    public static void main(String[] args) {
        try {
            //String HostAddrees = "www.google.com.mx";
            String HostAddrees = "148.202.37.106";
            //String HostAddrees = "Corei5Fco";

        //      InetAddress Host = InetAddress.getByName(HostAddrees);
        //      System.out.println(Host.isReachable(1000)); //tiempo antes que la llamada aborte
                //truco
                Process P = Runtime.getRuntime().exec("ping "+HostAddrees);
                BufferedReader inputStream = new BufferedReader(new InputStreamReader(P.getInputStream()));

                String CommandOutput = "";
        //      boolean isReachable = true;


                //leer el Output Stream of the command
                while ((CommandOutput = inputStream.readLine()) !=null) {
                    System.out.println(CommandOutput);


        //          if(CommandOutput.contains("Destination host unreachable")){
        //              isReachable = false;
        //              break;
        //          }
                }


        //      if(isReachable)
        //          System.out.println("Host is reachable!");
        //      else
        //          System.out.println("Host is not reachable!");

        } catch (IOException e) {
            System.out.println(e.toString());
        }
    }
}
