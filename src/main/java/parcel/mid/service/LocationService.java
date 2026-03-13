package parcel.mid.service;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import parcel.mid.domain.Location;
import parcel.mid.repository.LocationRepository;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
@Service

public class LocationService {

    @Autowired
    private LocationRepository locationRepository;

    public Page<Location> findAll(Pageable pageable) {
        return locationRepository.findAll(pageable);
    }

    public Location findById(UUID id) {
        return locationRepository.findById(id).orElse(null);
    }

    public String saveChildLocation(Location location, String parentId) {
        if (parentId != null) {
            Location parent = locationRepository.findById(UUID.fromString(parentId)).orElse(null);
            if (parent == null) {
                return "Parent location not found.";
            }
            location.setParent(parent);
        }

        locationRepository.save(location);
        return "Location saved successfully.";
    }

    public boolean existsByCode(String code) {
        return locationRepository.existsByCode(code);
    }
}
