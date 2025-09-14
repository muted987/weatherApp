package com.muted987.services;

import com.muted987.dto.location.LocationCardDto;
import com.muted987.dto.location.LocationDto;
import com.muted987.dto.user.UserResponseDto;
import com.muted987.mapper.LocationMapper;
import com.muted987.mapper.UserMapper;
import com.muted987.models.Location;
import com.muted987.repository.locationRepository.LocationRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Service
@Transactional
public class LocationService {

    private final SessionService sessionSerivce;

    private final LocationRepository locationRepository;
    private final LocationMapper locationMapper;
    private final UserService userService;
    private final UserMapper userMapper;
    private final WeatherApiService weatherApiService;

    public void save(LocationDto locationDto, String sessionId){
        UserResponseDto user = getUserResponseDto(sessionId);
        locationDto.setUser(user);
        locationRepository.save(locationMapper.fromLocationDto(locationDto));
    }

    public List<LocationCardDto> getAllLocationsOfUser(String sessionId){
       UserResponseDto user = getUserResponseDto(sessionId);
       List<Location> locations = locationRepository.getAllLocationsOfUser(userMapper.fromUserResponseDto(user));
       List<LocationCardDto> locationCardDtos = new ArrayList<>();
       for (Location location : locations){
           locationCardDtos.add(weatherApiService.getJsonByLocationCoordinates(locationMapper.toCoordinates(location)));
       }
       return locationCardDtos;
    }

    public void removeLocation(String locationName, String sessionId) {
        locationRepository.removeLocation(userMapper.fromUserResponseDto(getUserResponseDto(sessionId)), locationName);
    }

    private UserResponseDto getUserResponseDto(String sessionId) {
        return userService.getUserById(sessionSerivce.getUserIdBySessionId(sessionId));
    }
}
