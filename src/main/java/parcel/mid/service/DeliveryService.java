package parcel.mid.service;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import parcel.mid.domain.Delivery;
import parcel.mid.repository.DeliveryRepository;

@Service
public class DeliveryService {

    @Autowired
    private DeliveryRepository deliveryRepository;

    public List<Delivery> findAll() {
        return deliveryRepository.findAll();
    }

    public Delivery findById(UUID id) {
        return deliveryRepository.findById(id).orElse(null);
    }

    public Delivery save(Delivery delivery) {
        return deliveryRepository.save(delivery);
    }
}
