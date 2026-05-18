/* Ejercicio para el alumno, validad una IP_Address */
package TCP;

import java.util.Scanner;
public class ValidateIP_9 {
    public static void main(String[] args) {
        Scanner Teclado = new Scanner(System.in);
        String IpAddress = new String();
        System.out.println("Ingrese una IP para checar si es una IP válida: ");
        IpAddress = Teclado.next();
        if(validarIpAddress(IpAddress))
            System.out.println("Esa Ip es válida");
        else
            System.out.println("Esa Ip no es válida");
    }

    public static boolean validarIpAddress(String IpAddress) {
        String Numeros[] = IpAddress.split("\\.");
        if(Numeros.length != 4){
            return false;
        }
        for (String Str: Numeros) {
            int i = Integer.parseInt(Str);
            if(i<0 || i>255)
                return false;

        }
        return true;
    }

}
