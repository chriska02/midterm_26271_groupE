package parcel.mid.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import parcel.mid.domain.Tracking;
import parcel.mid.service.TrackingService;

@RestController
@RequestMapping("/api/trackings")
public class TrackingController {

    @Autowired
    private TrackingService trackingService;

    @GetMapping
    public List<Tracking> findAll() {
        return trackingService.findAll();
    }

    @GetMapping("/{id}")
    public Tracking getById(@PathVariable UUID id) {
        return trackingService.findById(id);
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public Tracking create(@RequestBody Tracking tracking) {
        return trackingService.save(tracking);
    }
}
