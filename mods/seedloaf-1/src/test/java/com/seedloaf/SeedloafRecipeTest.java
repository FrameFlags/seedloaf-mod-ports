package com.seedloaf;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SeedloafRecipeTest {
    @Test
    void seedloaf_recipe_feature() {
        assertEquals("[CF-PORTER-SENTINEL] RECIPE seedloaf", SeedloafMod.RECIPE);
        assertTrue(SeedloafMod.RECIPE.contains("seedloaf"));
    }
}