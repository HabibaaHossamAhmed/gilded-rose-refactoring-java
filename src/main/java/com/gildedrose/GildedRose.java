package com.gildedrose;

import com.gildedrose.factories.ItemUpdaterFactory;
import com.gildedrose.interfaces.ItemUpdater;
import com.gildedrose.models.Item;

class GildedRose {
    public final Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (Item item : items) {
            ItemUpdater updater = ItemUpdaterFactory.create(item);
            updater.update(item);
        }
    }
}