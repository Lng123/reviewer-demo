package shop;

public class ShippingService {
    private final Repository<Order> orderRepository;

    public ShippingService(Repository<Order> orderRepository) {
        this.orderRepository = orderRepository;
    }

    public Order findShippableOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException("Order not found: " + id));
    }
}
