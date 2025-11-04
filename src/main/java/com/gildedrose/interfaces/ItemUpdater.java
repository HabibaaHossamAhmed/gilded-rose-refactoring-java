package com.gildedrose.interfaces;

import com.gildedrose.models.Item;

public interface ItemUpdater {
    void update(Item item);
    default void ensureQualityLimits(Item item) {
        if (item.quality > 50) {
            item.quality = 50;
        }
        if (item.quality < 0) {
            item.quality = 0;
        }
    }

}
