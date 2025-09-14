package com.muted987.services;


import com.muted987.dto.location.Coordinates;
import com.muted987.dto.location.LocationCardDto;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

@RequiredArgsConstructor
@Service
public class WeatherApiService {

    private final RestTemplate restTemplate;
    @Value("openweather.api.key")
    private static String apiKey;

    public List<Coordinates> getCoordinatesByLocationName(String location){
        String request = "https://api.openweathermap.org/geo/1.0/direct?q=" + location + "&limit=5&appid=" + apiKey;
        System.out.println(request);
        return Arrays.stream(Objects.requireNonNull(restTemplate.getForObject(request, Coordinates[].class))).toList();
    }

    public LocationCardDto getJsonByLocationCoordinates(Coordinates coordinates){
        String request = "https://api.openweathermap.org/data/2.5/weather?lat=" + coordinates.getLat() + "&lon=" + coordinates.getLon() + "&appid=" + apiKey;
        System.out.println(request);
        return restTemplate.getForObject(request, LocationCardDto.class);
    }

}
