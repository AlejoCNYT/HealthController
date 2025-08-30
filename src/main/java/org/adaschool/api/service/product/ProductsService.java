package org.adaschool.api.service.product;

import org.adaschool.api.repository.product.Product;

import java.util.List;
import java.util.Optional;

import org.adaschool.api.repository.product.Product;

import java.util.List;
import java.util.Optional;

public interface ProductsService {

    Product save(Product product);

    // ——— API que probablemente ya existe con otros nombres ———
    Product create(Product product);                 // si no existe, deja un stub y luego implementas
    List<Product> findAll();
    Optional<Product> findById(String id);
    Product update(String id, Product product);      // o Product update(Product product);

    List<Product> all();

    void deleteById(String id);

    // ——— Wrappers para que compile tu controller actual ———
    default Product createProduct(Product p) { return create(p); }

    default List<Product> getAllProducts() { return findAll(); }

    default Product updateProduct(String id, Product p) {
        return update(id, p);
    }

    default void deleteProduct(String id) { deleteById(id); }

    Product update(Product product, String productId);
}
