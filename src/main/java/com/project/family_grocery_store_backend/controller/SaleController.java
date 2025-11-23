package com.project.family_grocery_store_backend.controller;

import com.project.family_grocery_store_backend.dto.SaleDTO;
import com.project.family_grocery_store_backend.model.Sale;
import com.project.family_grocery_store_backend.service.SaleService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/sales")
@CrossOrigin(origins = "*")
public class SaleController {

    private final SaleService service;

    public SaleController(SaleService service) {
        this.service = service;
    }

    @PostMapping
    public Sale create(@Valid @RequestBody SaleDTO dto) {
        return service.createSale(dto);
    }
}
