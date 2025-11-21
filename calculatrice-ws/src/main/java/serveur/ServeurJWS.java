package serveur;

import jakarta.xml.ws.Endpoint;
import service.Calculatrice;

public class ServeurJWS {
    public static void main(String[] args) {
        // Changez 8080 en 8081 ou 9090
        String url = "http://localhost:8081/calculatrice";
        Endpoint.publish(url, new Calculatrice());
        System.out.println("Service web publié à l'adresse : " + url);
        System.out.println("WSDL disponible à : " + url + "?wsdl");
    }
}
