package com.seedloaf;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SeedloafItemTest {
    @Test
    void seedloaf_item_feature() {
        assertEquals("[CF-PORTER-SENTINEL] ITEM seedloaf", SeedloafMod.ITEM);
        assertTrue(SeedloafMod.ITEM.contains("seedloaf"));
    }
}