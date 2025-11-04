package com.gildedrose.updaters;

import com.gildedrose.models.Item;
import com.gildedrose.interfaces.ItemUpdater;

/**
 * Handles update logic for "Sulfuras, Hand of Ragnaros".
 *
 * Rules:
 *  - Never sold or decreases in quality.
 *  - Quality and sellIn remain constant.
 */
public class SulfurasUpdater implements ItemUpdater {

    @Override
    public void update(Item item) {
        // Do nothing — Sulfuras never changes.
    }
}
