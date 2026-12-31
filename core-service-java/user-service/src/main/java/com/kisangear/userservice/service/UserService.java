package com.kisangear.userservice.service;

import com.kisangear.userservice.dto.AddressDto;
import com.kisangear.userservice.dto.ApiResponse;
import com.kisangear.userservice.entity.Address;
import com.kisangear.userservice.entity.User;
import com.kisangear.userservice.exception.ResourceNotFoundException;
import com.kisangear.userservice.repository.AddressRepository;
import com.kisangear.userservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final AddressRepository addressRepository;
    private final ModelMapper modelMapper;

    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
    }

    public AddressDto addAddress(Long userId, AddressDto addressDto) {
        User user = getUserById(userId);
        Address address = modelMapper.map(addressDto, Address.class);
        address.setUser(user);
        Address saved = addressRepository.save(address);
        return modelMapper.map(saved, AddressDto.class);
    }

    public List<AddressDto> getUserAddresses(Long userId) {
        getUserById(userId); // validates user exists
        return addressRepository.findByUserId(userId)
                .stream()
                .map(addr -> modelMapper.map(addr, AddressDto.class))
                .toList();
    }

    public ApiResponse deleteAddress(Long addressId) {
        Address address = addressRepository.findById(addressId)
                .orElseThrow(() -> new ResourceNotFoundException("Address not found with id: " + addressId));
        addressRepository.delete(address);
        return new ApiResponse(true, "Address deleted successfully");
    }
    
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}
