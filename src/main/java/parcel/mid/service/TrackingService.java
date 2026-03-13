package parcel.mid.service;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import parcel.mid.domain.Tracking;
import parcel.mid.repository.TrackingRepository;

@Service
public class TrackingService {

    @Autowired
    private TrackingRepository trackingRepository;

    public List<Tracking> findAll() {
        return trackingRepository.findAll();
    }

    public Tracking findById(UUID id) {
        return trackingRepository.findById(id).orElse(null);
    }

    public Tracking save(Tracking tracking) {
        return trackingRepository.save(tracking);
    }
}
