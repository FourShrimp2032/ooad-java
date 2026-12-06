package ua.edu.ucu.apps.orders.order;

import java.io.PrintStream;

/** A second observer: prints a log line for every status change. Added without touching Order. */
public class LoggingOrderObserver implements OrderObserver {
    private final PrintStream out;

    public LoggingOrderObserver() {
        this(System.out);
    }

    public LoggingOrderObserver(PrintStream out) {
        this.out = out;
    }

    @Override
    public void update(Order order, OrderStatus status) {
        out.printf("[order #%d] %s (total %.2f)%n", order.getId(), status, order.calculateTotalPrice());
    }
}
