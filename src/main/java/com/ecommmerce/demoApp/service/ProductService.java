package com.ecommmerce.demoApp.service;

import com.ecommmerce.demoApp.dto.ProductRequest;
import com.ecommmerce.demoApp.dto.ProductResponse;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

public interface ProductService {

    public ProductResponse createNewProduct(ProductRequest productRequest) throws Exception;

    public ProductResponse updateProduct(ProductRequest productRequest, Long id) throws Exception;

    public ProductResponse getProductById(Long id) throws Exception;

    public List<ProductResponse> getProducts() throws Exception;

    public Boolean deleteProduct(Long id) throws Exception;
}
