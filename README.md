
# Gilded Rose Refactoring (Java)

This project is a **clean refactor** of the famous [Gilded Rose Kata].  
It demonstrates **SOLID design**, **Factory Pattern**, and **test-driven refactoring** principles in Java.

---

## 🏗️ Project Overview

The original Gilded Rose code had all logic inside a single class, making it hard to extend or maintain.  
This refactor organizes item behaviors into separate, testable components.

### ✅ Goals of the Refactor
- Follow **Single Responsibility Principle (SRP)**  
- Remove complex `if/else` blocks  
- Support new item types easily  
- Ensure comprehensive test coverage
- Maintain the original business rules

---

## 🧩 Architecture

### 📁 Package Structure

```com.gildedrose
│
├── factories/
│   └── ItemUpdaterFactory.java        → Creates the right updater for each item type
│
├── interfaces/
│   └── ItemUpdater.java               → Common interface for all updaters
│
├── models/
│   └── Item.java                      → Core model representing a store item
│
├── updaters/
│   ├── AgedBrieUpdater.java           → Handles "Aged Brie" behavior
│   ├── BackstageUpdater.java          → Handles "Backstage passes" behavior
│   ├── ConjuredUpdater.java           → Handles "Conjured" items (degrade twice as fast)
│   ├── NormalItemUpdater.java         → Handles regular items
│   └── SulfurasUpdater.java           → Handles legendary items (no change)
│
└── GildedRose.java                    → Main entry point; delegates to correct updater
```
