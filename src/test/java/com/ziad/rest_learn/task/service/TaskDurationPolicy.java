package com.ziad.rest_learn.task.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TaskDurationPolicyTest {
    private TaskDurationPolicy policy;
    @BeforeEach
    void setUp() {
        policy = new TaskDurationPolicy();
    }
    @Test
    void shouldClassifyShortTask() {
        assertEquals("SHORT", policy.classify(20));
    }

    @Test
    void shouldClassifyMediumTask() {
        assertEquals("MEDIUM", policy.classify(40));
    }

    @Test
    void shouldClassifyLongTask() {
        assertEquals("LONG", policy.classify(70));
    }

    @Test
    void shouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> policy.classify(-1));
    }

    // boundaries
    @Test
    void shouldClassify30MinutesAsShort() {
        assertEquals("SHORT", policy.classify(30));
    }
    @Test
    void shouldClassify31MinutesAsMedium() {
        assertEquals("MEDIUM", policy.classify(31));
    }
}