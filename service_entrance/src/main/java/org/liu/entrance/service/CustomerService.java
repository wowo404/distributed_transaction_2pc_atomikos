package org.liu.entrance.service;

import lombok.RequiredArgsConstructor;
import org.liu.common.Customer;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Transactional
@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public void save(Customer customer) {
        customerRepository.save(customer);
    }

    public void edit(Customer customer) {
        customerRepository.save(customer);
    }
}
