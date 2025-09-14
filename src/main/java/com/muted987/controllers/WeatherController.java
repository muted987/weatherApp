package com.muted987.controllers;

import com.muted987.dto.location.Coordinates;
import com.muted987.dto.location.LocationCardDto;
import com.muted987.dto.location.LocationDto;
import com.muted987.services.LocationService;
import com.muted987.services.WeatherApiService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

import static com.muted987.utils.constants.WebRoute.REDIRECT;
import static com.muted987.utils.constants.WebRoute.WEATHER;

@Controller
@RequiredArgsConstructor
@RequestMapping(WEATHER)
public class WeatherController {

    private final WeatherApiService weatherApiService;
    private final LocationService locationService;

    @GetMapping
    public String getJson(@RequestParam(value = "location", required = false) String location,
                          @CookieValue(name="SESSIONID", required = false) String sessionId,
                          Model model){
        if (sessionId != null){
            model.addAttribute("authorized", true);
        } else {
            model.addAttribute("authorized", false);
        }
        if (location == null){
            model.addAttribute("weatherDatas", null);
            return WEATHER;
        }
        List<Coordinates> locationCoordinates = weatherApiService.getCoordinatesByLocationName(location);
        List<LocationCardDto> weatherDatas = new ArrayList<>();
        for (Coordinates coordinates : locationCoordinates) {
            weatherDatas.add(weatherApiService.getJsonByLocationCoordinates(coordinates));
        }
        model.addAttribute("weatherDatas",  weatherDatas);
//        model.addAttribute("location", LocationDto.builder()
//                                                .latitude(weatherData.getCoord().getLat())
//                                                .longitude(weatherData.getCoord().getLon())
//                                                .name(weatherData.getName())
//                                                .build());
        return WEATHER;
    }

    @PostMapping
    public String saveWeather(@ModelAttribute LocationDto locationDto,
                              @CookieValue(name="SESSIONID", required = false) String sessionId){
        locationService.save(locationDto, sessionId);
        return REDIRECT+WEATHER;
    }



}
