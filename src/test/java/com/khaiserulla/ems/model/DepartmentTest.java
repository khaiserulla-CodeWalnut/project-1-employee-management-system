package com.khaiserulla.ems.model;

import com.khaiserulla.ems.exception.InvalidEmployeeException;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class DepartmentTest {
    @ParameterizedTest
    @CsvSource({"' it ', IT", "hr, HR", "Finance, FINANCE", "SALES, SALES", "oPerations, OPERATIONS"})
    void acceptsKnownDepartmentsWithMixedCaseAndWhitespace(String input, Department expected) {
        assertEquals(expected, Department.fromText(input));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   ", "Engineering"})
    void rejectsMissingOrUnknownDepartment(String input) {
        assertThrows(InvalidEmployeeException.class, () -> Department.fromText(input));
    }
}
