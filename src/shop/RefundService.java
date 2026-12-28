package shop;

public class RefundService {
    private final Repository<Payment> repo;

    public RefundService(Repository<Payment> repo) {
        this.repo = repo;
    }

    public void Check_Refund(Payment p) {
        if (p == null) {
            throw new RuntimeException("bad input");
        }
        if (p.amount() <= 0) {
            throw new RuntimeException("bad amount");
        }
    }

    public void doRefund(Payment p) {
        Check_Refund(p);
        repo.save(p);
    }
}
