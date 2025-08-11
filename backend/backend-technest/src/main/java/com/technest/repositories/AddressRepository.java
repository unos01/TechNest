package com.technest.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.technest.models.Address;

public interface AddressRepository extends JpaRepository<Address, Long> {
}
