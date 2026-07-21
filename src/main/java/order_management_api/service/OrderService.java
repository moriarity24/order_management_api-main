package order_management_api.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import order_management_api.CustomExceptions.InsufficientStockException;
import order_management_api.CustomExceptions.InvalidOrderException;
import order_management_api.CustomExceptions.OrderNotFoundException;
import order_management_api.CustomExceptions.ProductNotFoundException;
import order_management_api.CustomExceptions.UnauthorizedOrderException;
import order_management_api.CustomExceptions.UserNotFoundException;
import order_management_api.dto.OrderItemRequest;
import order_management_api.dto.OrderRequest;
import order_management_api.model.Order;
import order_management_api.model.OrderItem;
import order_management_api.model.OrderStatus;
import order_management_api.model.Product;
import order_management_api.model.Role;
import order_management_api.model.User;
import order_management_api.repository.OrderRepository;
import order_management_api.repository.ProductRepository;
import order_management_api.repository.UserRepository;

@Service
public class OrderService {

    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;

    public OrderService(UserRepository userRepository,
                        ProductRepository productRepository,
                        OrderRepository orderRepository) {
        this.userRepository = userRepository;
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
    }
    public List<Order> getOrdersByUserId(User user){
       User users = userRepository.findById(user.getId()).orElseThrow(()-> new UserNotFoundException("User with user id " + user.getId() + " Not Found"));
       return orderRepository.findByUser(users);
    }
    public List<Order>getAllOrders()
    {
        return orderRepository.findAll();
    }

    public Order getOrderById(Long id)
    {
        return orderRepository.findById(id).orElseThrow(()->new OrderNotFoundException( 
            "Order Not Found with Order id " + id) 
        );
    }
    @Transactional // this is for atomicity either everything suceeds or nothing happens
    public Order placeOrder(OrderRequest request) {
        validateOrderRequest(request);

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new UserNotFoundException(
                        "User with id " + request.getUserId() + " not found"));

        if (user.getRole() != Role.USER) {
            throw new UnauthorizedOrderException(
                    "Only users with the USER role can place orders");
        }

        Order order = new Order();
        order.setUser(user);
        order.setOrderDate(LocalDateTime.now());
        order.setStatus(OrderStatus.PLACED);

        List<OrderItem> orderItems = new ArrayList<>();

        for (OrderItemRequest itemRequest : request.getItems()) {
            validateOrderItem(itemRequest);

            Product product = productRepository.findById(itemRequest.getProductId())
                    .orElseThrow(() -> new ProductNotFoundException(
                            "Product with id " + itemRequest.getProductId() + " not found"));

            if (product.getStockQuantity() < itemRequest.getQuantity()) {
                throw new InsufficientStockException(
                        "Insufficient stock for product " + product.getId()
                                + ". Available: " + product.getStockQuantity()
                                + ", requested: " + itemRequest.getQuantity());
            }

            product.setStockQuantity(product.getStockQuantity() - itemRequest.getQuantity());
            //productRepository.save(product);

            OrderItem orderItem = new OrderItem(itemRequest.getQuantity(), order, product);
            orderItems.add(orderItem);
        }

        order.setOrderItems(orderItems);
        return orderRepository.save(order);

    
    }
    

    private void validateOrderRequest(OrderRequest request) {
        if (request == null) {
            throw new InvalidOrderException("Order request must not be null");
        }
        if (request.getUserId() == null) {
            throw new InvalidOrderException("User id must not be null");
        }
        if (request.getItems() == null || request.getItems().isEmpty()) {
            throw new InvalidOrderException("Order must contain at least one item");
        }
    }

    private void validateOrderItem(OrderItemRequest itemRequest) {
        if (itemRequest == null) {
            throw new InvalidOrderException("Order item must not be null");
        }
        if (itemRequest.getProductId() == null) {
            throw new InvalidOrderException("Product id must not be null");
        }
        if (itemRequest.getQuantity() <= 0) {
            throw new InvalidOrderException("Order item quantity must be greater than zero");
        }
    }
}
