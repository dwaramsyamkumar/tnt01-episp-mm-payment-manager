package com.lbg.episp.payment.manager.service;

import com.lbg.episp.payment.manager.model.PaymentRequest;
import com.lbg.episp.payment.manager.model.ProductDTO;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;

import java.util.List;
import java.util.Optional;

public interface ProductService {

    //generatePaymentRequestUrl();


    List<ProductDTO> getAllProducts();
    Optional<ProductDTO> getProductById(Long id);
    ProductDTO saveProduct(ProductDTO productDTO);
    ProductDTO updateProduct(Long id, ProductDTO productDTO);
    void deleteProduct(Long id);

    String generatePaymentRequestUrl(@NotBlank String authorization, String name, String name1, @NotBlank String correlationId, String lbgClientId, @Valid PaymentRequest payment);
}