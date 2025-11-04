package com.gildedrose;

import com.gildedrose.models.Item;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GildedRoseTest {

    private GildedRose createApp(String name, int sellIn, int quality) {
        return new GildedRose(new Item[]{new Item(name, sellIn, quality)});
    }

    private Item getItem(GildedRose app) {
        return app.items[0];
    }
    @Nested
    class AgedBrieTests {

        @ParameterizedTest
        @CsvSource({"Aged Brie, 1, 10", "Aged Brie, 5, 0"})
        void shouldIncreaseInQualityOverTime(String name, int sellIn, int quality) {
            GildedRose app = createApp(name, sellIn, quality);
            app.updateQuality();
            assertEquals(quality + 1, getItem(app).quality);
        }

        @Test
        void shouldIncreaseByTwoAfterExpiration() {
            GildedRose app = createApp("Aged Brie", 0, 10);
            app.updateQuality();
            assertEquals(12, getItem(app).quality);
        }

        @Test
        void shouldNeverExceedMaxQuality() {
            GildedRose app = createApp("Aged Brie", 5, 50);
            app.updateQuality();
            assertEquals(50, getItem(app).quality);
        }
    }

    @Nested
    class SulfurasTests {

        @ParameterizedTest
        @CsvSource({
                "'Sulfuras, Hand of Ragnaros', 1, 10",
                "'Sulfuras, Hand of Ragnaros', 0, 10"
        })
        void shouldNeverChangeInQualityOrSellIn(String name, int sellIn, int quality) {
            GildedRose app = createApp(name, sellIn, quality);
            app.updateQuality();
            Item item = getItem(app);
            assertEquals(quality, item.quality);
            assertEquals(sellIn, item.sellIn);
        }
    }

    @Nested
    class BackstagePassTests {

        @ParameterizedTest
        @CsvSource({
                "Backstage passes to a TAFKAL80ETC concert, 6, 14",
                "Backstage passes to a TAFKAL80ETC concert, 7, 10",
                "Backstage passes to a TAFKAL80ETC concert, 8, 9",
                "Backstage passes to a TAFKAL80ETC concert, 9, 4",
                "Backstage passes to a TAFKAL80ETC concert, 10, 5"
        })
        void shouldIncreaseByTwoWhenTenDaysOrLess(String name, int sellIn, int quality) {
            GildedRose app = createApp(name, sellIn, quality);
            app.updateQuality();
            assertEquals(quality + 2, getItem(app).quality);
        }

        @ParameterizedTest
        @CsvSource({
                "Backstage passes to a TAFKAL80ETC concert, 5, 10",
                "Backstage passes to a TAFKAL80ETC concert, 4, 12",
                "Backstage passes to a TAFKAL80ETC concert, 3, 9",
                "Backstage passes to a TAFKAL80ETC concert, 2, 3",
                "Backstage passes to a TAFKAL80ETC concert, 1, 1"
        })
        void shouldIncreaseByThreeWhenFiveDaysOrLess(String name, int sellIn, int quality) {
            GildedRose app = createApp(name, sellIn, quality);
            app.updateQuality();
            assertEquals(quality + 3, getItem(app).quality);
        }

        @Test
        void shouldDropQualityToZeroAfterConcert() {
            GildedRose app = createApp("Backstage passes to a TAFKAL80ETC concert", 0, 10);
            app.updateQuality();
            assertEquals(0, getItem(app).quality);
        }

        @Test
        void shouldNeverExceedMaxQuality() {
            GildedRose app = createApp("Backstage passes to a TAFKAL80ETC concert", 5, 60);
            app.updateQuality();
            assertEquals(50, getItem(app).quality);
        }
    }

    @Nested
    class ConjuredItemTests {

        @ParameterizedTest
        @CsvSource({"Conjured, 3, 6", "Conjured, 5, 10"})
        void shouldDecreaseQualityTwiceAsFast(String name, int sellIn, int quality) {
            GildedRose app = createApp(name, sellIn, quality);
            app.updateQuality();
            assertEquals(quality - 2, getItem(app).quality);
        }

        @Test
        void shouldDecreaseByFourWhenExpired() {
            GildedRose app = createApp("Conjured", 0, 10);
            app.updateQuality();
            assertEquals(6, getItem(app).quality);
        }

        @Test
        void shouldNotGoBelowZero() {
            GildedRose app = createApp("Conjured", 0, 1);
            app.updateQuality();
            assertEquals(0, getItem(app).quality);
        }

        @Test
        void shouldDecreaseSellInByOne() {
            GildedRose app = createApp("Conjured", 3, 6);
            app.updateQuality();
            assertEquals(2, getItem(app).sellIn);
        }

        @Test
        void shouldCapQualityAtFifty() {
            GildedRose app = createApp("Conjured", 5, 60);
            app.updateQuality();
            assertEquals(50, getItem(app).quality);
        }
    }

    @Nested
    class RegularItemTests {

        @Test
        void shouldDecreaseQualityByOneEachDay() {
            GildedRose app = createApp("regularItem", 5, 10);
            app.updateQuality();
            assertEquals(9, getItem(app).quality);
        }

        @Test
        void shouldDegradeQualityTwiceAsFastAfterSellInDate() {
            GildedRose app = createApp("regularItem", 0, 10);
            app.updateQuality();
            assertEquals(8, getItem(app).quality);
        }

        @ParameterizedTest
        @CsvSource({"regularItem, 1, 0", "regularItem, 0, 0"})
        void shouldNotAllowNegativeQuality(String name, int sellIn, int quality) {
            GildedRose app = createApp(name, sellIn, quality);
            app.updateQuality();
            assertEquals(0, getItem(app).quality);
        }

        @ParameterizedTest
        @CsvSource({"regularItem, 1, 51", "regularItem, 1, 100"})
        void shouldNotIncreaseQualityAboveFifty(String name, int sellIn, int quality) {
            GildedRose app = createApp(name, sellIn, quality);
            app.updateQuality();
            assertEquals(50, getItem(app).quality);
        }

        @Test
        void shouldStopDecreasingQualityWhenZero() {
            GildedRose app = createApp("regularItem", 10, 0);
            app.updateQuality();
            assertEquals(0, getItem(app).quality);
        }

        @Test
        void shouldHandleLargeValuesGracefully() {
            GildedRose app = createApp("regularItem", 100, 50);
            app.updateQuality();
            Item item = getItem(app);
            assertEquals(49, item.quality);
            assertEquals(99, item.sellIn);
        }

        @ParameterizedTest
        @CsvSource({"regularItem, 5, 10", "regularItem, 0, 10"})
        void shouldDecreaseSellInByOneEachDay(String name, int sellIn, int quality) {
            GildedRose app = createApp(name, sellIn, quality);
            app.updateQuality();
            assertEquals(sellIn - 1, getItem(app).sellIn);
        }

        @Test
        void shouldCapQualityAtFifty() {
            GildedRose app = createApp("regularItem", 5, 51);
            app.updateQuality();
            assertEquals(50, getItem(app).quality);
        }
    }


}
