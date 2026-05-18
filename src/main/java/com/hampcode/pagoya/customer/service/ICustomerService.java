package com.hampcode.pagoya.customer.service;

import com.hampcode.pagoya.customer.model.Customer;

public interface ICustomerService {
    Customer create(Customer customer);
    Customer findById(Long id);
}
