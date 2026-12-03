package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GradeCalculatorTest {

    private GradeCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new GradeCalculator();
    }

    @ParameterizedTest
    @CsvSource({
            "95, A",
            "85, B",
            "75, C",
            "65, D",
            "55, E",
            "45, FX",
            "30, F"
    })
    void getLetterReturnsCorrectGrade(int score, String expected) {
        assertEquals(expected, calculator.getLetter(score));
    }

    @Test
    void getLetterThrowsForInvalidScore() {
        assertThrows(IllegalArgumentException.class, () -> calculator.getLetter(101));
    }

    @Test
    void isPassedWorks() {
        assertTrue(calculator.isPassed(51));
        assertFalse(calculator.isPassed(50));
    }

    @Test
    void getAverageWorks() {
        assertEquals(80.0, calculator.getAverage(List.of(70, 80, 90)), 0.001);
    }
}