package com.frameflags.seedloaf;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SeedloafTest {
    @Test
    void testModId() {
        assertEquals("seedloaf", Seedloaf.MOD_ID);
    }
    
    @Test
    void testSeedLoafExists() {
        assertNotNull(Seedloaf.SEED_LOAF);
    }
    
    @Test
    void testFoodComponent() {
        assertNotNull(SeedloafFoodComponents.SEED_LOAF);
        assertEquals(6, SeedloafFoodComponents.SEED_LOAF.getNutrition());
        assertEquals(0.6f, SeedloafFoodComponents.SEED_LOAF.getSaturationModifier());
    }
}
