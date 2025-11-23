package com.project.family_grocery_store_backend.service;

import com.project.family_grocery_store_backend.dto.SaleDTO;
import com.project.family_grocery_store_backend.dto.SaleItemDTO;
import com.project.family_grocery_store_backend.model.*;
import com.project.family_grocery_store_backend.repository.ProductRepository;
import com.project.family_grocery_store_backend.repository.SaleRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SaleService {

    private final SaleRepository saleRepository;
    private final PaymentMethodService paymentMethodService;
    private final ProductRepository productRepository;

    public SaleService(SaleRepository saleRepository,
                       PaymentMethodService paymentMethodService,
                       ProductRepository productRepository) {

        this.saleRepository = saleRepository;
        this.paymentMethodService = paymentMethodService;
        this.productRepository = productRepository;
    }

    public Sale createSale(SaleDTO dto) {

        PaymentMethod paymentMethod =
                paymentMethodService.findById(dto.getPaymentMethodId());

        Sale sale = new Sale();
        sale.setSubtotal(dto.getSubtotal());
        sale.setTotal(dto.getTotal());
        sale.setAmountReceived(dto.getAmountReceived());
        sale.setChangeAmount(dto.getChangeAmount());
        sale.setSaleDate(dto.getSaleDate());
        sale.setPaymentMethod(paymentMethod);

        List<SaleItem> saleItems = new ArrayList<>();

        for (SaleItemDTO itemDTO : dto.getItems()) {
            Product product = productRepository.findById(itemDTO.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            SaleItem item = new SaleItem();
            item.setProduct(product);
            item.setQuantity(itemDTO.getQuantity());
            item.setUnitPrice(product.getSalePrice());
            item.setTotalPrice(product.getSalePrice() * itemDTO.getQuantity());
            item.setSale(sale);

            saleItems.add(item);

            product.setStockQuantity(product.getStockQuantity() - itemDTO.getQuantity());
            productRepository.save(product);
        }

        sale.setItems(saleItems);

        return saleRepository.save(sale);
    }
}
