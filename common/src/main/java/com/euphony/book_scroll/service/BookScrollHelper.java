package com.euphony.book_scroll.service;

/** Tracks the fractional wheel movement for one open book. */
public final class BookScrollHelper {
    private double progress;

    public int turns(double amount, int speed, int page, int pageCount) {
        progress += amount * Math.clamp(speed, 1, 10);
        int requested = (int) progress;
        progress -= requested;
        // Forward turns must stop before the editor would append a blank page.
        return Math.clamp(requested, Math.min(0, page + 1 - pageCount), page);
    }
}
