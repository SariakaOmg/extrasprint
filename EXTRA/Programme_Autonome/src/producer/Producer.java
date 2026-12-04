package producer;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import com.rabbitmq.client.MessageProperties;
import com.google.gson.Gson;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.WriterException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;

import java.nio.charset.StandardCharsets;

public class Producer {
    static class PatientDto {
        String IdPatient;
    }

    private static final String QUEUE_NAME = "ids_queue";
    static final String API_GETALL  = "http://localhost:8081/Extra/Getall";
    // static final String URL_FICHE   = "http://172.16.5.81:8081/Extra/patient?idPatient=";   // contenu du QR code
    // static final String DOSSIER_CDN = "/usr/local/cdn/patient";         // où sauver les images

    public static void main(String[] args) throws Exception {
        HttpRequest req = HttpRequest.newBuilder(URI.create(API_GETALL)).GET().build();
        HttpClient client = HttpClient.newHttpClient();
        
        // mandefa an le izy :
        HttpResponse<String> rep = client.send(req, HttpResponse.BodyHandlers.ofString());

        if (rep.statusCode() != 200) {
            System.err.println("Erreur API : HTTP " + rep.statusCode());
            return;
        }

        PatientDto[] patients = new Gson().fromJson(rep.body(), PatientDto[].class);
        if (patients == null || patients.length == 0) {
            System.out.println("Aucun patient reçu.");
            return;
        }

        ConnectionFactory factory = new ConnectionFactory();

        // indique que le RABBITMQ tourne sur le meme machine que le java (Producer et Consumer)
        factory.setHost("localhost");

        try (Connection connection = factory.newConnection();
             Channel channel = connection.createChannel()) {

            channel.queueDeclare(QUEUE_NAME, true, false, false, null);

            for (PatientDto p : patients) {
                String message = "{\"id\":" + p.IdPatient + "}";

                channel.basicPublish(
                    "",
                    QUEUE_NAME,
                    MessageProperties.PERSISTENT_TEXT_PLAIN,
                    message.getBytes(StandardCharsets.UTF_8)
                );

                System.out.println("[Producer] Envoyé : " + message);
            }
    
        }
    }
}