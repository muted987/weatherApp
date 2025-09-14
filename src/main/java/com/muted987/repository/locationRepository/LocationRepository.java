package com.muted987.repository.locationRepository;

import com.muted987.models.Location;
import com.muted987.models.User;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

public interface LocationRepository {

    Optional<Location> save(Location location);

    List<Location> getAllLocationsOfUser(User user);

    void removeLocation(User user, String locationName);

    Optional<Location> getLocation(Location location);

}
