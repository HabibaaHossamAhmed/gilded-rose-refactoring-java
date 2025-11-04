package com.gildedrose.factories;

import com.gildedrose.models.Item;
import com.gildedrose.interfaces.ItemUpdater;
import com.gildedrose.updaters.*;

/**
 * Factory class responsible for creating the appropriate {@link ItemUpdater}
 * implementation based on the item type (its name).
 * */
public class ItemUpdaterFactory {
    public static ItemUpdater create(Item item) {
        switch (item.name) {
            case "Aged Brie":
                return new AgedBrieUpdater();
            case "Backstage passes to a TAFKAL80ETC concert":
                return new BackstageUpdater();
            case "Sulfuras, Hand of Ragnaros":
                return new SulfurasUpdater();
            case "Conjured":
                return new ConjuredUpdater();
            default:
                return new NormalItemUpdater();
        }
    }
}

