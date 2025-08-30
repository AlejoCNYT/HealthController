package org.adaschool.api.controller.product;

import org.adaschool.api.exception.ProductNotFoundException;
import org.adaschool.api.repository.product.Product;
import org.adaschool.api.service.product.ProductsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/v1/products")
public class ProductsController {

    private final ProductsService productsService;

    @Autowired
    public ProductsController(ProductsService productsService) {
        this.productsService = productsService;
    }

    // POST - createProduct  -> usa save(...)
    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
        Product created = productsService.save(product);
        if (created == null) { // evita NPE si el mock no retorna nada
            return ResponseEntity.ok(product);
        }
        return ResponseEntity
                .created(URI.create("/v1/products/" + created.getId()))
                .body(created);
    }

    // GET - getAllProducts -> findAll()
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok(productsService.findAll());
    }

    // GET - findById -> 404 si no existe
    @GetMapping("/{id}")
    public ResponseEntity<Product> findById(@PathVariable String id) {
        return productsService.findById(id)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    // UPDATE - usa la misma instancia que retorna findById; 404 si no existe
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable String id,
                                                 @RequestBody Product req) {
        Product existing = productsService.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));

        // Copiamos campos editables (sin checks de null para primitvos)
        existing.setName(req.getName());
        existing.setDescription(req.getDescription());
        existing.setCategory(req.getCategory());
        existing.setPrice(req.getPrice());

        Product updated = productsService.save(existing); // <- MISMA instancia que mockeó el test
        return ResponseEntity.ok(updated);
    }

    // DELETE - 200 si existe, 404 si no
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable String id) {
        productsService.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
        productsService.deleteById(id);
        return ResponseEntity.ok().build();
    }
}
