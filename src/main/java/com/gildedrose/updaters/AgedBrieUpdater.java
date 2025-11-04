package com.gildedrose.updaters;

import com.gildedrose.models.Item;
import com.gildedrose.interfaces.ItemUpdater;

/**
 * Handles update logic for "Aged Brie".
 *
 * Rules:
 *  - Quality increases with age.
 *  - Quality increases by 1 each day before sell date.
 *  - After the sell date, quality increases twice as fast.
 *  - Quality cannot exceed 50.
 */
public class AgedBrieUpdater implements ItemUpdater {

    @Override
    public void update(Item item) {
        item.sellIn--; // day passes

        // increases with age
        item.quality++;

        // after sell date, increases twice as fast
        if (item.sellIn < 0) {
            item.quality++;
        }

        ensureQualityLimits(item); // make sure stays 0–50
    }
}
