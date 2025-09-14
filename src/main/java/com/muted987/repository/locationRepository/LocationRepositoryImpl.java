package com.muted987.repository.locationRepository;

import com.muted987.exceptions.NotUniqueLocationException;
import com.muted987.models.Location;
import com.muted987.models.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.PersistenceException;
import org.springframework.stereotype.Repository;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static com.muted987.utils.constants.ExceptionMessages.NOT_UNIQUE_LOCATION_EXCEPTION_MESSAGE;

@Repository
public class LocationRepositoryImpl implements LocationRepository{

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public Optional<Location> save(Location location) {
        try {
            entityManager.persist(location);
            return Optional.of(location);
        } catch (PersistenceException p){
            if (p instanceof org.hibernate.exception.ConstraintViolationException cve) {
                if ("unique_three_columns".equals(cve.getConstraintName())){
                    throw new NotUniqueLocationException(NOT_UNIQUE_LOCATION_EXCEPTION_MESSAGE, location.getName());
                }
            }
            return Optional.empty();
        }
        catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public List<Location> getAllLocationsOfUser(User user) {
       String hql = "FROM Location m JOIN m.user u WHERE u.id = :userId";
       try {
           return entityManager.createQuery(hql, Location.class)
                   .setParameter("userId", user.getId())
                   .getResultList();
       } catch (Exception e){
            return Collections.emptyList();
       }
    }

    @Override
    public void removeLocation(User user, String locationName) {
        String hql = "DELETE FROM Location m WHERE m.user = :userId AND m.name = :locationName";
        try {
            entityManager.createQuery(hql)
                    .setParameter("userId", user)
                    .setParameter("locationName", locationName)
                    .executeUpdate();
        }
        catch (Exception e){}
    }

    @Override
    public Optional<Location> getLocation(Location location) {
        String hql = "FROM Location m WHERE m.user = :userId AND m.latitude = :latitude AND m.longitude = :longitude";
        try {
            return Optional.of(entityManager.createQuery(hql, Location.class)
                    .setParameter("userId", location.getUser().getId())
                    .setParameter("longitude", location.getLongitude())
                    .setParameter("latitude", location.getLatitude())
                    .getSingleResult());
        }
        catch (Exception e){
            return Optional.empty();
        }
    }
}
