import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws URISyntaxException, IOException, InterruptedException {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ip del servidor");
        String ip = sc.nextLine();


        String[] pistas = {"pista1", "pista2", "pista3"};
        for (int i = 0; i < 3; i++) {
            System.out.println(consumeAPI(ip, pistas[i]));
            System.out.println("quieres resolver?");
            String opcion = sc.nextLine();
            if (opcion.equals("si")) {
                System.out.println("nombre del personaje:");
                String personaje = sc.nextLine();
                String response = consumeAPI(ip, "resolver/" + personaje);
                System.out.println(response);
                if (response.equals("true")) {
                    System.out.println("has ganado");
                    break;
                }
            }
        }

    }


    public static String consumeAPI(String ip, String path) throws URISyntaxException, IOException, InterruptedException {
            URI targetURI = new URI("http://" + ip + ":8080/" + path);
            HttpRequest httpRequest = HttpRequest.newBuilder().uri(targetURI).GET().build();
            HttpClient httpClient = HttpClient.newHttpClient();
            HttpResponse<String> response = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());
            return response.body();
    }
}