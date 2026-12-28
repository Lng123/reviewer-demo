package shop;

public class PaymentService {
    private final Repository<Payment> paymentRepository;

    public PaymentService(Repository<Payment> paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    public void validatePayment(Payment payment) {
        if (payment == null) {
            throw new PaymentValidationException("Payment is required");
        }
        if (payment.amount() <= 0) {
            throw new PaymentValidationException("Amount must be positive");
        }
    }

    public void processPayment(Payment payment) {
        validatePayment(payment);
        paymentRepository.save(payment);
    }
}
