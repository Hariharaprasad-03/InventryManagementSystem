package com.zsgs.inventory.strategy;

import com.zsgs.inventory.model.Product;
import java.util.List;

public interface InventoryStrategy {
    void sortProducts(List<Product> products);
}
