package com.muted987.dto.location;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.muted987.dto.user.UserResponseDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.bind.annotation.ModelAttribute;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LocationDto {

    @JsonProperty("locationName")
    private String name;
    private Double latitude;
    private Double longitude;
    private UserResponseDto user;

    public void setLocationName(String locationName){
        this.name = locationName;
    }


}
