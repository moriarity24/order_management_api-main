package order_management_api.controller;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import  org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import order_management_api.dto.ProductRequest;
import order_management_api.model.Product;
import order_management_api.service.ProductService;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductService service;
    public  ProductController(ProductService service)
    {
        this.service = service;
    }
   @GetMapping
    public ResponseEntity<List<Product>>getAllProducts(){
       return ResponseEntity.ok(service.getProducts());
    }
    @GetMapping("/{id}")
    public ResponseEntity<Product>getProductById(@PathVariable long id)
    {
        return ResponseEntity.ok(service.getProductById(id));
    }

    @PostMapping
    public ResponseEntity<Product>createProduct(@Valid @RequestBody ProductRequest req){
        Product product = service.createProduct(req);
        return ResponseEntity.status(201).body(product);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean>deleteProduct(@PathVariable Long id){
        return ResponseEntity.status(200).body(service.deleteProduct(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Boolean>updateProduct(@PathVariable Long id, @Valid @RequestBody ProductRequest req){
        return ResponseEntity.status(200).body(service.updateProduct(id, req));
    }
}
