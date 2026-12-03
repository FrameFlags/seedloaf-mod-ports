package me.b0iizz.advancednbttooltip;

import net.minecraft.util.Identifier;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AdvancedNBTTooltipsTest {
    @Test
    void modid_feature() {
        assertEquals("advancednbttooltip", AdvancedNBTTooltips.modid);
        assertNotNull(AdvancedNBTTooltips.modid);
    }

    @Test
    void id_factory_feature() {
        Identifier id = AdvancedNBTTooltips.id("test");
        assertEquals("advancednbttooltip", id.getNamespace());
        assertEquals("test", id.getPath());
    }

    @Test
    void registered_tooltips_feature() {
        // Verify the registered tooltips map is accessible and not null
        assertNotNull(AdvancedNBTTooltips.getRegisteredTooltips());
        assertTrue(AdvancedNBTTooltips.getRegisteredTooltips() instanceof java.util.Set);
    }
}