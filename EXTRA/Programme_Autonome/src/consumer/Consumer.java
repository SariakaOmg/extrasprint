package consumer;

import com.google.gson.Gson;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
 
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import com.rabbitmq.client.DeliverCallback;

import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Consumer {
    private static final String QUEUE_NAME = "ids_queue";
    private static final Pattern ID_PATTERN = Pattern.compile("\"id\"\\s*:\\s*(\\d+)");

    static final String URL_FICHE   = "http://172.16.5.81:8081/Extra/patient?idPatient=";   // contenu du QR code
    static final String DOSSIER_CDN = "/usr/local/cdn/patient";         // où sauver les images


    public static void main(String[] args) throws Exception {
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");

        Connection connection = factory.newConnection();
        Channel channel = connection.createChannel();

        channel.queueDeclare(QUEUE_NAME, true, false, false, null);

        // Demande à RabbitMQ de n'envoyer qu'un seul message non acquitté à la fois à ce consumer
        channel.basicQos(1);

        System.out.println("[Consumer] En attente de messages. Ctrl+C pour arrêter.");

        DeliverCallback deliverCallback = (consumerTag, delivery) -> {
            String message = new String(delivery.getBody(), StandardCharsets.UTF_8);
            Matcher matcher = ID_PATTERN.matcher(message);
            String itemId;
            if (matcher.find()) {
                itemId = matcher.group(1);
            } else {
                itemId = "inconnu";
            }
            System.out.println("[Consumer] Reçu : " + message + " -> id = " + itemId);

            // Ton traitement métier ici
                Path dossier = Path.of(DOSSIER_CDN, itemId);
                Files.createDirectories(dossier);
            
                BitMatrix matrice = new MultiFormatWriter()
                        .encode(URL_FICHE + itemId, BarcodeFormat.QR_CODE, 300, 300);

                // matrice (1er argument) C'est la grille 300 × 300 de points noirs et blancs créée à la ligne précédente.
                // writeToPath transfoeme le BigMatrix en image
                MatrixToImageWriter.writeToPath(matrice, "JPG", dossier.resolve("qrcode.jpeg"));
            
                System.out.println("OK : " + itemId + " -> " + dossier.resolve("qrcode.jpeg"));
            //

            channel.basicAck(delivery.getEnvelope().getDeliveryTag(), false);
        };

        channel.basicConsume(QUEUE_NAME, false, deliverCallback, consumerTag -> {});
    }
}