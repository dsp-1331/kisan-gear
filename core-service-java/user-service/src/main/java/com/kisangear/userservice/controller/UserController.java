package com.kisangear.userservice.controller;

import com.kisangear.userservice.dto.AddressDto;
import com.kisangear.userservice.dto.ApiResponse;
import com.kisangear.userservice.entity.User;
import com.kisangear.userservice.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }


    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }

    @PostMapping("/{userId}/addresses")
    public ResponseEntity<AddressDto> addAddress(@PathVariable Long userId, @Valid @RequestBody AddressDto addressDto) {
        return new ResponseEntity<>(userService.addAddress(userId, addressDto), HttpStatus.CREATED);
    }

    @GetMapping("/{userId}/addresses")
    public ResponseEntity<List<AddressDto>> getUserAddresses(@PathVariable Long userId) {
        return ResponseEntity.ok(userService.getUserAddresses(userId));
    }

    @DeleteMapping("/addresses/{addressId}")
    public ResponseEntity<ApiResponse> deleteAddress(@PathVariable Long addressId) {
        return ResponseEntity.ok(userService.deleteAddress(addressId));
    }
}
