package parcel.mid.service;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import parcel.mid.domain.Shipment;
import parcel.mid.repository.ShipmentRepository;

@Service
public class ShipmentService {

    @Autowired
    private ShipmentRepository shipmentRepository;

    public List<Shipment> findAll() {
        return shipmentRepository.findAll();
    }

    public Shipment findById(UUID id) {
        return shipmentRepository.findById(id).orElse(null);
    }

    public Shipment save(Shipment shipment) {
        return shipmentRepository.save(shipment);
    }
}
