package order_management_api.service;

import java.util.List;

import org.springframework.stereotype.Service;

import order_management_api.CustomExceptions.ProductNotFoundException;
import order_management_api.dto.ProductRequest;
import order_management_api.model.Product;
import order_management_api.repository.ProductRepository;

@Service
public class ProductService {
    
    private final ProductRepository repository;
     public ProductService(ProductRepository repository){
       this.repository = repository;
    }

    public List<Product>getProducts()
    {
        return  repository.findAll();
    }

    public Product getProductById(Long id)
    {
        return repository.findById(id).orElseThrow(()-> new ProductNotFoundException("Product with product id " + id + " Not Found"));
    }

    public Product createProduct(ProductRequest req)
    {
        Product product = new Product(req.getName(),req.getPrice(),req.getStockQuantity());
        repository.save(product);
        return product;
    }
    public Boolean deleteProduct(Long id){
        Product product = repository.findById(id).orElseThrow(()-> new ProductNotFoundException("Product with product id " + id + " Not Found"));
        repository.delete(product);
        return true;
    }

}
