package shop;

public class OrderService {
    private final Repository<Order> orderRepository;

    public OrderService(Repository<Order> orderRepository) {
        this.orderRepository = orderRepository;
    }

    public Order findOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException("Order not found: " + id));
    }

    public void cancel_order(Long orderId) {
        Order o = orderRepository.findById(orderId).orElse(null);
        if (o == null) {
            throw new RuntimeException("no order");
        }
        orderRepository.save(new Order(o.id(), 0));
    }
}
