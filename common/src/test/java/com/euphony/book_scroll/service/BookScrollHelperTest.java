package com.euphony.book_scroll.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BookScrollHelperTest {
    private final BookScrollHelper scroll = new BookScrollHelper();

    @Test
    void accumulatesFractionalStepsInBothDirections() {
        assertEquals(0, scroll.turns(-0.5, 1, 1, 4));
        assertEquals(-1, scroll.turns(-0.5, 1, 1, 4));
        assertEquals(0, scroll.turns(0.25, 1, 2, 4));
        assertEquals(1, scroll.turns(0.75, 1, 2, 4));
    }

    @Test
    void appliesAccelerationAndStopsAtExistingPages() {
        assertEquals(-5, scroll.turns(-1, 5, 0, 10));
        assertEquals(-1, scroll.turns(-1, 5, 8, 10));
        assertEquals(0, scroll.turns(-1, 5, 9, 10));
        assertEquals(1, scroll.turns(1, 5, 1, 10));
        assertEquals(0, scroll.turns(1, 5, 0, 10));
    }
}
