package com.okbasalman.product_service.domain.port.input;

import java.util.List;

import com.okbasalman.grpc.DeleteVariantRequest;
import com.okbasalman.grpc.GetVariantByIdRequest;
import com.okbasalman.grpc.ProductVariantResponse;
import com.okbasalman.product_service.domain.dto.DeleteProductResultDto;
import com.okbasalman.product_service.domain.dto.ProductCreateDto;
import com.okbasalman.product_service.domain.model.Product;

public interface ProductUseCase {
    Product getProductById(Long id);

    // Other Methods
    Product createProduct(ProductCreateDto dto);
    List<Product> getAllProducts();
    Product updateProduct(Product product);
    DeleteProductResultDto deleteProduct(Long id);
    Product decreaseStock(Long productVariantId, int quantity);

   
}
