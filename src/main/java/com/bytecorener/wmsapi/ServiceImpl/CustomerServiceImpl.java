package com.bytecorener.wmsapi.ServiceImpl;

import com.bytecorener.wmsapi.DTO.CustomerDto;
import com.bytecorener.wmsapi.Entity.Customer;
import com.bytecorener.wmsapi.Exception.ResourceNotFoundException;
import com.bytecorener.wmsapi.Helper.EntityMapper;
import com.bytecorener.wmsapi.Repository.CustomerRepository;
import com.bytecorener.wmsapi.Service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository customerRepository;

    public List<CustomerDto> findAll() {
        return customerRepository.findAll().stream().map(EntityMapper::toCustomerDto).toList();
    }

    public CustomerDto findById(Long id) {
        return EntityMapper.toCustomerDto(getCustomer(id));
    }

    public CustomerDto create(CustomerDto dto) {
        Customer customer = new Customer();
        apply(customer, dto);
        return EntityMapper.toCustomerDto(customerRepository.save(customer));
    }

    public CustomerDto update(Long id, CustomerDto dto) {
        Customer customer = getCustomer(id);
        apply(customer, dto);
        return EntityMapper.toCustomerDto(customerRepository.save(customer));
    }

    public void delete(Long id) {
        customerRepository.delete(getCustomer(id));
    }

    private void apply(Customer customer, CustomerDto dto) {
        customer.setName(dto.getName());
        customer.setPhone(dto.getPhone());
        customer.setEmail(dto.getEmail());
        customer.setAddress(dto.getAddress());
    }

    private Customer getCustomer(Long id) {
        return customerRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Customer not found"));
    }
}
