package com.gildedrose.updaters;

import com.gildedrose.interfaces.ItemUpdater;
import com.gildedrose.models.Item;

/**
 * Handles updating logic for "Conjured" items.
 * These items degrade in quality twice as fast as normal items.
 */
public class ConjuredUpdater implements ItemUpdater {

        @Override
        public void update(Item item) {
            item.sellIn--;
            // degrade quality by 2 normally, or 4 if expired
            item.quality -= (item.sellIn < 0 ? 4 : 2);
            ensureQualityLimits(item);
        }


}
