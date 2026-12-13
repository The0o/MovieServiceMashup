package fr.univangers.mashup.client.service;

import fr.univangers.mashup.client.dto.MovieInformationDto;
import fr.univangers.mashup.client.exception.MovieInformationNotFoundException;

public interface MovieInformationService {

    MovieInformationDto findMovieInformation(String title) throws MovieInformationNotFoundException;
}
