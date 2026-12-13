import fr.univangers.movieservice.thrift.MovieDto;
import fr.univangers.movieservice.thrift.MovieService;
import org.apache.thrift.TException;
import org.apache.thrift.protocol.TJSONProtocol;
import org.apache.thrift.protocol.TProtocol;
import org.apache.thrift.transport.THttpClient;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print("Que voulez vous faire ?\nPour trouver un film, tapez 1.\nPour ajouter un film, tapez 2.\n");
            while (!scanner.hasNextInt()) {
                System.out.println("Veuillez entrer un chiffre\n");
                scanner.next();
            }
            int optionChoisi = scanner.nextInt();
            if (optionChoisi != 1 && optionChoisi != 2) {
                System.out.println("Chiffre non valide, seul les options 1 et 2 sont valides\n");
            }
            if (optionChoisi == 1) {
                System.out.println("Vous voulez trouvez un film. Veuillez indiquer le nom du film.\n");
                String nomFilm = scanner.next();
                try {
                    String url = "http://localhost:8081/api/movies?title=" + URLEncoder.encode(nomFilm, StandardCharsets.UTF_8);
                    HttpResponse<String> response = HttpClient.newHttpClient().send(HttpRequest.newBuilder(URI.create(url)).GET().build(), HttpResponse.BodyHandlers.ofString());
                    System.out.println(response.body());
                } catch (Exception e) {
                    System.out.println("Erreur : " + e.getMessage());
                }
            }
            if (optionChoisi == 2) {
                System.out.println("Vous voulez ajouter un film\nVeuillez d'abord indiquer le nouveau nom du film\n");
                String nomFilm = scanner.next();
                System.out.println("Maintenant, l'année du film\n");
                String anneeFilm = scanner.next();
                System.out.println("Maintenant, la date de la visualisation de ce film\n");
                String dateVisualisationFilm = scanner.next();
                System.out.println("Ainsi que sa note\n");
                String noteFilm = scanner.next();
                try {
                    THttpClient transport = new THttpClient("http://localhost:8080/thrift/MovieService");
                    try {
                        transport.open();
                        TProtocol protocol = new TJSONProtocol(transport);
                        new MovieService.Client(protocol).addMovie(new MovieDto(nomFilm, Short.parseShort(anneeFilm), dateVisualisationFilm, Short.parseShort(noteFilm)));
                        System.out.println("Film ajoute : " + nomFilm);
                    } finally {
                        transport.close();
                    }
                } catch (TException e) {
                    System.out.println("Erreur : " + e.getMessage());
                }
            }
        }
    }
}