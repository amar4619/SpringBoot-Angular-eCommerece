package com.learnjavaandangular.ecommerce.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.learnjavaandangular.ecommerce.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer,Long>{

}
