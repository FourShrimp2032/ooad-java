package ua.edu.ucu.apps.orders.delivery;

import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import ua.edu.ucu.apps.orders.order.Item;

/** Delivers with DHL; the tracking note starts with "DHL". */
public class DhlDeliveryStrategy implements Delivery {
    private static final AtomicLong NEXT_PARCEL = new AtomicLong(1);

    @Override
    public String deliver(List<Item> items) {
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("nothing to deliver");
        }
        return String.format("DHL: %d item(s), tracking number DHL%09d",
                items.size(), NEXT_PARCEL.getAndIncrement());
    }
}
