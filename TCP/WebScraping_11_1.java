/* Web Scraping = Extraer información de sitios WEB de forma automatizada
   El ejemplo saca de una página de internet el valor del dolar en tiempo real
   Clases utilizadas:  URL y URLConnection
   URL = Uniform Resource Locator
   http://example.com
   http = identificador de protocolo
   resource name = example.com */
package TCP;
import java.io.*;
import java.net.*;
import java.util.regex.*;

public class WebScraping_11_1 {
    public static void main(String[] args) throws MalformedURLException, IOException {
        URL Url = new URL("https://www.eldolar.info/es-MX/mexico/dia/hoy");
        URLConnection MyURL = Url.openConnection(); //recibir un obejeto de tipo URLConección
        //Leer los datos de la URL en Entrada
        BufferedReader Entrada = new BufferedReader(new InputStreamReader(MyURL.getInputStream()));
        String Linea;
        //aparece asi en html =    <span class="xTimes" data-x="17.9661">17.9661</span>

        //</span> Dólar = <span class="xTimes" data-x="18.825">18.825</span>
        //String Patron = "<span class=\"xTimes\">(.*?)</span>"; //+ = al menos un caracter que cumpla * = todos
        String Patron = "<span class=xTimes>(.+?)</span>"; //+ = al menos un caracter que cumpla * = todos
        Pattern R = Pattern.compile(Patron);
        while((Linea = Entrada.readLine()) != null){
            //System.out.println(Linea);
            //if(Linea.contains("Dólar = <span class=\"xTimes\">")){
            if (Linea.contains("Dólar = <span class=xTimes>")){
                //System.out.println(Linea);
                Matcher m = R.matcher(Linea);
                m.find(); //primer negrita
                if(m.find()){ //segunda negrita
                    System.out.println("El valor actual del dolar es: "+m.group(1)); //Resultado buscado (valor del dolar)
                }
            }
        }
        Entrada.close();
    }
}
