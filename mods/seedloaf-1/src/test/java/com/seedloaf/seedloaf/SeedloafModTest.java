package com.seedloaf.seedloaf;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SeedloafModTest {
    @Test
    void seedloaf_item_feature() {
        assertNotNull(SeedloafMod.SEEDLOAF_ITEM);
        assertEquals("seedloaf", SeedloafMod.SEEDLOAF_ITEM.getId().getPath());
    }

    @Test
    void seedloaf_recipe_feature() {
        assertNotNull(SeedloafMod.SEEDLOAF_RECIPE);
        assertTrue(SeedloafMod.SEEDLOAF_RECIPE.contains("seedloaf"));
    }
}