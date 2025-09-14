package com.muted987.mapper;


import com.muted987.dto.location.Coordinates;
import com.muted987.dto.location.LocationDto;
import com.muted987.models.Location;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface LocationMapper {

    Location fromLocationDto(LocationDto locationDto);
    LocationDto toLocationDto(Location location);
    @Mapping(target ="lat", source = "location.latitude")
    @Mapping(target ="lon", source = "location.longitude")
    Coordinates toCoordinates(Location location);

}
