package com.gildedrose.updaters;

import com.gildedrose.models.Item;
import com.gildedrose.interfaces.ItemUpdater;

/**
 * Handles update logic for "Backstage passes".
 *
 * Rules:
 *  - Quality increases as the concert date approaches:
 *      +1 if more than 10 days left
 *      +2 if 10 days or less
 *      +3 if 5 days or less
 *  - After the concert (sellIn < 0), quality drops to 0.
 *  - Quality cannot exceed 50.
 */
public class BackstageUpdater implements ItemUpdater {

    private static final int BONUS_THRESHOLD_1 = 10;
    private static final int BONUS_THRESHOLD_2 = 5;

    @Override
    public void update(Item item) {
        item.sellIn--;

        if (item.sellIn < 0) {
            item.quality = 0;
        } else {
            item.quality++;

            if (item.sellIn < BONUS_THRESHOLD_1) item.quality++;
            if (item.sellIn < BONUS_THRESHOLD_2) item.quality++;
        }

        ensureQualityLimits(item);
    }

}
