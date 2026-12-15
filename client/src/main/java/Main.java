import fr.univangers.mashup.client.exception.MovieInformationNotFoundException;
import fr.univangers.mashup.client.service.MovieInformationService;
import fr.univangers.mashup.client.service.RestMovieInformationClient;
import fr.univangers.movieservice.thrift.MovieDto;
import fr.univangers.movieservice.thrift.MovieService;
import org.apache.thrift.TException;
import org.apache.thrift.protocol.TJSONProtocol;
import org.apache.thrift.protocol.TProtocol;
import org.apache.thrift.transport.THttpClient;

import java.util.Scanner;

public class Main {

    private static final MovieInformationService informationService = new RestMovieInformationClient();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print("Que voulez vous faire ?\nPour trouver un film, tapez 1.\nPour ajouter un film, tapez 2.\n");
            while (!scanner.hasNextInt()) {
                System.out.println("Veuillez entrer un chiffre\n");
                scanner.nextLine();
            }
            int optionChoisi = scanner.nextInt();
            scanner.nextLine();
            if (optionChoisi != 1 && optionChoisi != 2) {
                System.out.println("Chiffre non valide, seul les options 1 et 2 sont valides\n");
            }
            if (optionChoisi == 1) {
                System.out.println("Vous voulez trouvez un film. Veuillez indiquer le nom du film.\n");
                String nomFilm = scanner.nextLine();
                try {
                    System.out.println(informationService.findMovieInformation(nomFilm));
                } catch (MovieInformationNotFoundException e) {
                    System.out.println("Film introuvable : " + e.getMessage());
                } catch (RuntimeException e) {
                    System.out.println("Erreur : " + e.getMessage());
                }
            }
            if (optionChoisi == 2) {
                System.out.println("Vous voulez ajouter un film\nVeuillez d'abord indiquer le nouveau nom du film\n");
                String nomFilm = scanner.nextLine();
                System.out.println("Maintenant, l'année du film\n");
                String anneeFilm = scanner.nextLine();
                while (!anneeFilm.matches("\\d{1,4}")) {
                    System.out.println("Annee invalide, veuillez entrer un nombre (ex : 1999)\n");
                    anneeFilm = scanner.nextLine();
                }
                System.out.println("Maintenant, la date de la visualisation de ce film\n");
                String dateVisualisationFilm = scanner.nextLine();
                System.out.println("Ainsi que sa note\n");
                String noteFilm = scanner.nextLine();
                while (!noteFilm.matches("\\d{1,2}")) {
                    System.out.println("Note invalide, veuillez entrer un nombre (ex : 15)\n");
                    noteFilm = scanner.nextLine();
                }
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