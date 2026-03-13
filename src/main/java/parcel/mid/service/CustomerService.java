package parcel.mid.service;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import parcel.mid.domain.Customer;
import parcel.mid.repository.CustomerRepository;
import parcel.mid.repository.LocationRepository;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private LocationRepository locationRepository;

    public List<Customer> findAll() {
        return customerRepository.findAll();
    }

    public Customer findById(UUID id) {
        return customerRepository.findById(id).orElse(null);
    }

    public Customer save(Customer customer) {
        return customerRepository.save(customer);
    }

    public Customer saveCustomerWithVillage(Customer customer, String village) {
        if (village != null && !village.isBlank()) {
            var location = locationRepository.findByVillage(village);
            if (location != null) {
                customer.setLocation(location);
            }
        }
        return customerRepository.save(customer);
    }
}
