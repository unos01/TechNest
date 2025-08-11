package com.technest.service;

import java.util.List;

import com.technest.models.Address;
import com.technest.models.User;

public interface AddressService {
    Address addAddress(Address address, User user);
    List<Address> getAddressesByUser(User user);
    Address updateAddress(Long addressId, Address updatedAddress);
    void deleteAddress(Long addressId);
}
