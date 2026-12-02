package com.seedloaf.hello;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HelloModTest {
    @Test
    void hello_log_feature() {
        assertEquals("[CF-PORTER-SENTINEL] HELLO_IN_GAME hello", HelloMod.HELLO_IN_GAME);
        assertTrue(HelloMod.HELLO_IN_GAME.contains("hello"));
    }
}
