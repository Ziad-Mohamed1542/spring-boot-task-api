package com.ziad.rest_learn.task.service;

public class TaskDurationPolicy {

    public String classify(int minutes) {

        if (minutes <= 0) {
            throw new IllegalArgumentException(
                    "Duration must be positive"
            );
        }

        if (minutes <= 30) {
            return "SHORT";
        }

        if (minutes <= 60) {
            return "MEDIUM";
        }

        return "LONG";
    }
}