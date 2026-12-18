package com.marcelo.purchase.service;

import com.marcelo.purchase.entity.Product;
import com.marcelo.purchase.repository.ProductRepository;
import org.springframework.stereotype.Service;
import com.marcelo.purchase.exception.DuplicateProductCodeException;
import java.util.List;
import java.util.Optional;
import com.marcelo.purchase.dto.ProductRequestDTO;

@Service
public class ProductService {
    
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> findAll() {
        return productRepository.findByActiveTrue();
    }

    public Optional<Product> findById(Long id) {
        return productRepository.findById(id);
    }

    public Product create(ProductRequestDTO requestDTO) {

        if (productRepository.existsByCode(requestDTO.getCode())) {
            throw new DuplicateProductCodeException(
                "Ya existe un producto con el codigo " + requestDTO.getCode()
            );
        }
    
        Product product = Product.builder()
                .code(requestDTO.getCode())
                .name(requestDTO.getName())
                .description(requestDTO.getDescription())
                .price(requestDTO.getPrice())
                .active(true)
                .build();
    
        return productRepository.save(product);
    }

    public Optional<Product> update(Long id, Product productDetails) {
        return productRepository.findById(id)
                    .map(existingProduct -> {

                        if (!existingProduct.isActive()) {
                            throw new IllegalStateException(
                                "No se puede modificar un producto inactivo"
                            );
                        }

                        if(productRepository.existsByCodeAndIdNot(
                            productDetails.getCode(), id)) {

                                throw new DuplicateProductCodeException(
                                    "Ya existe un producto con el codigo " + productDetails.getCode()
                                );
                            }

                            existingProduct.setCode(productDetails.getCode());
                            existingProduct.setName(productDetails.getName());
                            existingProduct.setDescription(productDetails.getDescription());
                            existingProduct.setPrice(productDetails.getPrice());
                            
                            return productRepository.save(existingProduct);
                    });
                }

    public boolean deleteById(Long id) {
        return productRepository.findById(id)
                    .map(existingProduct -> {
                            existingProduct.setActive(false);
                            productRepository.save(existingProduct);
                            return true;
                    })
                    .orElse(false);         
    }
}
