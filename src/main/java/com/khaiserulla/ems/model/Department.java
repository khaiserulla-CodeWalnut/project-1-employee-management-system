package com.khaiserulla.ems.model;

import com.khaiserulla.ems.exception.InvalidEmployeeException;
import java.util.Arrays;

public enum Department {
    IT,
    HR,
    FINANCE,
    SALES,
    OPERATIONS;


    public static Department fromText(String text) {
        if (text == null || text.isBlank()) {
            throw new InvalidEmployeeException("Department is required");
        }
        try {
            return Department.valueOf(text.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new InvalidEmployeeException(
                "Unknown department: " + text + ". Allowed: " + Arrays.toString(values()));
        }
    }
}