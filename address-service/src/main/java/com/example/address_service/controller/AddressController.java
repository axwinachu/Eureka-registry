package com.example.address_service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("/addresses")
public class AddressController {
    @GetMapping("/{empId}")
    public String getAddress(@PathVariable int empId) {
        return "Address for employee " + empId;
    }
}

