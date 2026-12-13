package fr.univangers.mashup.client.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.net.URL;
import java.util.ArrayList;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class MovieInformationDto {

    private String title;
    private List<String> genres = new ArrayList<>();
    private URL posterPath;
    private Integer year;
    private List<CharacterDto> characters = new ArrayList<>();
    private boolean seen;
    private String visualisationDate;
    private Integer points;

    public MovieInformationDto() {
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<String> getGenres() {
        return genres;
    }

    public void setGenres(List<String> genres) {
        this.genres = genres;
    }

    public URL getPosterPath() {
        return posterPath;
    }

    public void setPosterPath(URL posterPath) {
        this.posterPath = posterPath;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public List<CharacterDto> getCharacters() {
        return characters;
    }

    public void setCharacters(List<CharacterDto> characters) {
        this.characters = characters;
    }

    public boolean isSeen() {
        return seen;
    }

    public void setSeen(boolean seen) {
        this.seen = seen;
    }

    public String getVisualisationDate() {
        return visualisationDate;
    }

    public void setVisualisationDate(String visualisationDate) {
        this.visualisationDate = visualisationDate;
    }

    public Integer getPoints() {
        return points;
    }

    public void setPoints(Integer points) {
        this.points = points;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Titre   : ").append(title).append('\n')
          .append("Annee   : ").append(year).append('\n')
          .append("Genres  : ").append(String.join(", ", genres)).append('\n')
          .append("Affiche : ").append(posterPath).append('\n')
          .append("Vu      : ").append(seen ? "oui" : "non");
        if (seen) {
            sb.append('\n')
              .append("Date de visionnage : ").append(visualisationDate).append('\n')
              .append("Note    : ").append(points);
        }
        sb.append('\n').append("Personnages :");
        for (CharacterDto character : characters) {
            sb.append("\n  - ").append(character);
        }
        return sb.toString();
    }
}
