package order_management_api.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import order_management_api.dto.OrderRequest ;
import order_management_api.model.Order;
import order_management_api.service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController 
{

    private final OrderService service;

    public OrderController(OrderService service)
    {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Order>placeOrder(@RequestBody @Valid OrderRequest request){
        Order order = service.placeOrder(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(order);
    }

    @GetMapping
    public ResponseEntity<List<Order>>getAllorders()
    {
        List<Order> order = service.getAllOrders();
        return ResponseEntity.status(200).body(order);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order>getOrderById(@PathVariable Long id)
    {
       return  ResponseEntity.status(200).body(service.getOrderById(id));
    }


}
