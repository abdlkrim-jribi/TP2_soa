package client;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;

public class CalculatriceClient {

    public static void main(String[] args) throws Exception {
        String endpoint = "http://localhost:8081/calculatrice";

        // Construire un message SOAP manuellement
        String soapRequest =
                "<?xml version=\"1.0\" encoding=\"utf-8\"?>" +
                "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" " +
                                  "xmlns:ser=\"http://service/\">" +
                "<soapenv:Header/>" +
                "<soapenv:Body>" +
                "<ser:somme>" +
                "<a>10</a>" +
                "<b>20</b>" +
                "</ser:somme>" +
                "</soapenv:Body>" +
                "</soapenv:Envelope>";

        // Ouvrir connexion HTTP
        URL url = new URL(endpoint);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();

        connection.setRequestMethod("POST");
        connection.setDoOutput(true);
        connection.setRequestProperty("Content-Type", "text/xml; charset=utf-8");
        connection.setRequestProperty("SOAPAction", ""); // SOAPAction peut être vide ou selon WSDL

        // Envoyer la requête SOAP
        try(OutputStream os = connection.getOutputStream()) {
            byte[] input = soapRequest.getBytes("utf-8");
            os.write(input, 0, input.length);
        }

        // Lire la réponse
        StringBuilder response = new StringBuilder();
        try(BufferedReader br = new BufferedReader(
                new InputStreamReader(connection.getInputStream(), "utf-8"))) {
            String responseLine;
            while ((responseLine = br.readLine()) != null) {
                response.append(responseLine.trim());
            }
        }

        // Afficher la réponse brute XML (à parser si besoin)
        System.out.println("Réponse SOAP: ");
        System.out.println(response.toString());

        // Extraction simple de la valeur résultat à faire avec un parser XML ou via substring (pas idéal)
    }
}
