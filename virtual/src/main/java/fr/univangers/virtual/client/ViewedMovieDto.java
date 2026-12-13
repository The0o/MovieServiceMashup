package fr.univangers.virtual.client;

// DTO de la facade MovieCollectionClient, independant de Thrift
public class ViewedMovieDto {

    private final String title;
    private final int year;
    private final String visualisationDate;
    private final int points;

    public ViewedMovieDto(String title, int year, String visualisationDate, int points) {
        this.title = title;
        this.year = year;
        this.visualisationDate = visualisationDate;
        this.points = points;
    }

    public String getTitle() {
        return title;
    }

    public int getYear() {
        return year;
    }

    public String getVisualisationDate() {
        return visualisationDate;
    }

    public int getPoints() {
        return points;
    }
}
