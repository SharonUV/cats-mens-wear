package cr.ufide.catsmenswear.dto;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Cart {
    private final List<CartItem> items = new ArrayList<>();

    public void addItem(CartItem item) {
        Optional<CartItem> existing = items.stream()
            .filter(i -> i.getProductId().equals(item.getProductId())
                      && i.getDesignId().equals(item.getDesignId())
                      && i.getSize().equals(item.getSize())
                      && i.getColor().equals(item.getColor()))
            .findFirst();
        if (existing.isPresent()) {
            CartItem e = existing.get();
            e.setQuantity(e.getQuantity() + item.getQuantity());
        } else {
            items.add(item);
        }
    }

    public void updateQuantity(int index, int quantity) {
        if (index >= 0 && index < items.size()) {
            items.get(index).setQuantity(Math.max(1, quantity));
        }
    }

    public void remove(int index) {
        if (index >= 0 && index < items.size()) items.remove(index);
    }

    public BigDecimal getTotal() {
        return items.stream()
            .map(CartItem::getLineTotal)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public List<CartItem> getItems() {
        return items;
    }
}