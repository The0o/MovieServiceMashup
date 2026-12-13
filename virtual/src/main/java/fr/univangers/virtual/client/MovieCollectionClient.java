package fr.univangers.virtual.client;

import java.util.Optional;

public interface MovieCollectionClient {

    Optional<ViewedMovieDto> findMovieByTitle(String title);

}
