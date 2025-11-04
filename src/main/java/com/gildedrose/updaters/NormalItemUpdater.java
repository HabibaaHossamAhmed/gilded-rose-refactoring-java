package com.gildedrose.updaters;

import com.gildedrose.models.Item;
import com.gildedrose.interfaces.ItemUpdater;

/**
 * Handles update logic for normal items.
 *
 * Rules:
 *  - Quality decreases by 1 each day before sell date.
 *  - Quality decreases twice as fast after the sell date.
 *  - Quality is never negative.
 */
public class NormalItemUpdater implements ItemUpdater {

    @Override
    public void update(Item item) {
        item.sellIn--; // decrease sell-in every day

        // degrade quality by 1 normally, or 2 if expired
        int degradeRate = item.sellIn < 0 ? 2 : 1;
        item.quality -= degradeRate;

        // ensure the value stays between 0 and 50
        ensureQualityLimits(item);
    }
}
