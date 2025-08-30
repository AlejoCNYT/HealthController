package org.adaschool.api.service.product;

import org.adaschool.api.repository.product.Product;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductsServiceMap implements ProductsService {
    @Override
    public Product save(Product product) {
        return null;
    }

    @Override
    public Product create(Product product) {
        return null;
    }

    @Override
    public List<Product> findAll() {
        return List.of();
    }

    @Override
    public Optional<Product> findById(String id) {
        return Optional.empty();
    }

    @Override
    public Product update(String id, Product product) {
        return null;
    }

    @Override
    public List<Product> all() {
        return null;
    }

    @Override
    public void deleteById(String id) {

    }

    @Override
    public Product createProduct(Product p) {
        return ProductsService.super.createProduct(p);
    }

    @Override
    public List<Product> getAllProducts() {
        return ProductsService.super.getAllProducts();
    }

    @Override
    public Product updateProduct(String id, Product p) {
        return ProductsService.super.updateProduct(id, p);
    }

    @Override
    public void deleteProduct(String id) {
        ProductsService.super.deleteProduct(id);
    }

    @Override
    public Product update(Product product, String productId) {
        return null;
    }
}
