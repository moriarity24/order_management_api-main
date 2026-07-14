package order_management_api.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import  org.springframework.stereotype.Repository;

import order_management_api.model.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    
}
