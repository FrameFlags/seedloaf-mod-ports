package com.seedloaf.cflivebad;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CFLiveBadModTest {
    @Test
    void hello_log_feature() {
        assertEquals("[CF-PORTER-SENTINEL] HELLO_IN_GAME hello", CFLiveBadMod.HELLO_IN_GAME);
        assertTrue(CFLiveBadMod.HELLO_IN_GAME.contains("hello"));
    }
}