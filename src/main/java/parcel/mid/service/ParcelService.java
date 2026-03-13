package parcel.mid.service;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import parcel.mid.domain.Parcel;
import parcel.mid.repository.ParcelRepository;

@Service
public class ParcelService {

    @Autowired
    private ParcelRepository parcelRepository;

    public List<Parcel> findAll() {
        return parcelRepository.findAll();
    }

    public Parcel findById(UUID id) {
        return parcelRepository.findById(id).orElse(null);
    }

    public Parcel save(Parcel parcel) {
        return parcelRepository.save(parcel);
    }
}
