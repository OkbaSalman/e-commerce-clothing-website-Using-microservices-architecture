package com.okbasalman.product_service.domain.port.output;

import java.util.List;

import com.okbasalman.grpc.DeleteProductResponse;
import com.okbasalman.grpc.DeleteVariantRequest;
import com.okbasalman.grpc.GetVariantByIdRequest;
import com.okbasalman.grpc.ProductVariantResponse;
import com.okbasalman.product_service.domain.dto.DeleteProductResultDto;
import com.okbasalman.product_service.domain.dto.ProductCreateDto;
import com.okbasalman.product_service.domain.model.Product;

public interface ProductRepositoryPort {
    Product findById(Long id);

    // Other Methods
    Product create(ProductCreateDto dto);
    List<Product> findAll();
    Product update(Product product);
    DeleteProductResultDto deleteById(Long id);
    Product decreaseStock(Long productVariantId, int quantity);

   
}
