package com.mycompany.series;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SeriesTest {

    private Series series;

    @BeforeEach
    void setUp() {
        series = new Series();
    }

    // ---------------- TEST CASES ----------------

    @Test
    void TestSearchSeries() {
        series.addSeries("S001", "Breaking Bad", "18", "62");
        SeriesModel result = series.findSeries("S001");
        assertNotNull(result);
        assertEquals("Breaking Bad", result.SeriesName);
    }

    @Test
    void TestSearchSeries_SeriesNotFound() {
        SeriesModel result = series.findSeries("S999");
        assertNull(result);
    }

    @Test
    void TestUpdateSeries() {
        series.addSeries("S002", "Old Show", "15", "10");
        boolean updated = series.updateSeries("S002", "New Show", "16", "12");
        assertTrue(updated);
        SeriesModel result = series.findSeries("S002");
        assertEquals("New Show", result.SeriesName);
        assertEquals("16", result.SeriesAge);
        assertEquals("12", result.SeriesNumberOfEpisodes);
    }

    @Test
    void TestDeleteSeries() {
        series.addSeries("S003", "Delete Me", "14", "8");
        boolean deleted = series.deleteSeries("S003");
        assertTrue(deleted);
        assertNull(series.findSeries("S003"));
    }

    @Test
    void TestDeleteSeries_SeriesNotFound() {
        boolean deleted = series.deleteSeries("S999");
        assertFalse(deleted);
    }

    @Test
    void TestSeriesAgeRestriction_AgeValid() {
        assertDoesNotThrow(() -> {
            series.addSeries("S004", "Cartoon Show", "10", "20");
        });
    }

    @Test
    void TestSeriesAgeRestriction_SeriesAgeInValid() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            series.addSeries("S005", "Invalid Show", "25", "5");
        });
        assertEquals("Invalid age restriction", exception.getMessage());
    }
}