/*
 Detecta las tarjetas de red instaladas en un equipo
 */
package principal;

import java.io.*;
import java.net.*;
import java.util.Enumeration;
import java.util.List;

public class NetworkInterfaceEjemplo_10 {
    public static void main(String[] args) {
        try {
            InetAddress Address = InetAddress.getByName("192.168.1.82");
            //getByInetAdress() //Cuando ya sabemos la dirección
            //getByName()       //Cuando ya sabemos el nombre
            //getNetworkInterface() //retorna la lista completa de interfaces en la compu, la mejor, sin saber nada
            //NetworkInterface NetworkI = NetworkInterface.getByInetAddress(Address);
            //NetworkInterface NetworkI = NetworkInterface.getByName("wlan0"); //da el mismo resultado que getByName()
            Enumeration <NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();

            while(networkInterfaces.hasMoreElements()){

                NetworkInterface NetworkI = networkInterfaces.nextElement();

                if(NetworkI != null){
                    System.out.println("NIC Name: "+NetworkI.getName());
                    System.out.println("NIC Display Name: "+NetworkI.getDisplayName());
                    System.out.println("NIC get hardware address (MAC): "+ConvertirByteAstring(NetworkI.getHardwareAddress()));
                    System.out.println("MTU: "+NetworkI.getMTU()); //Maximun transmission unit
                    NetworkInterface ParentInterface = NetworkI.getParent();

                    if(ParentInterface!=null)
                        System.out.println("Parent Interface: "+ParentInterface.getDisplayName());
                    else
                        System.out.println("No Parent Interface");

                    System.out.println("Is loopBack: "+NetworkI.isLoopback());
                    System.out.println("Is Up: "+NetworkI.isUp());
                    System.out.println("Is Virtual "+NetworkI.isVirtual());
                    System.out.println("Support MultiCast? "+NetworkI.supportsMulticast());
                    //Enumeration<InetAddress> nIfAddress = NetworkI.getInetAddresses();
                    List<InterfaceAddress> Lista = NetworkI.getInterfaceAddresses();
                    for (int i = 0; i < Lista.size(); i++) {
                        System.out.println("Ip address: "+ (Lista.get(i).getAddress().getHostAddress()));
                    }
                    System.out.println("");
                    System.out.println("________________________________________________");
                    System.out.println("");

                }//if(NetworkI != null)
                else{
                    System.out.println("Interface no encontrada"); //si es null
                }
            } // while(NetworkInterfaces.hasMoreElements())
        } catch (Exception e) {
            System.out.println(e.toString());
        }
    }

    public static String ConvertirByteAstring(byte mac[]){
        if (mac == null)
            return null;
        StringBuilder Sb = new StringBuilder(18);
        for (byte b: mac){
            if (Sb.length()>0){
                Sb.append(":");
            }
            Sb.append(String.format("%02x", b));
        }
        return Sb.toString();
    }
}
