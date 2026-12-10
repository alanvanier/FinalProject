package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class DepartmentTest {

    // isDepartmentNameValid
    @Test
    void testIsDepartmentNameValid1() {
        Assertions.assertTrue(Department.isDepartmentNameValid("Computer Science"));
    }

    @Test
    void testIsDepartmentNameValid2() {
        Assertions.assertFalse(Department.isDepartmentNameValid("Math 101"));       // digits
    }

    @Test
    void testIsDepartmentNameValid3() {
        Assertions.assertFalse(Department.isDepartmentNameValid("Art & Design"));   // symbol
    }

    @Test
    void testIsDepartmentNameValid4() {
        Assertions.assertFalse(Department.isDepartmentNameValid(""));
    }

    @Test
    void testIsDepartmentNameValid5() {
        Assertions.assertFalse(Department.isDepartmentNameValid(null));
    }

    // constructor
    @Test
    void testConstructorValid() {
        Department department = new Department("computer science");
        Assertions.assertEquals("Computer Science", department.getDepartmentName());
        Assertions.assertTrue(department.getDepartmentId().startsWith("D"));
        Assertions.assertEquals(3, department.getDepartmentId().length());
    }

    @Test
    void testConstructorInvalid() {
        Department department = new Department("Math 101");
        Assertions.assertNull(department.getDepartmentId());
        Assertions.assertNull(department.getDepartmentName());
    }

    // setDepartmentName
    @Test
    void testSetDepartmentName() {
        Department department = new Department("Math");
        department.setDepartmentName("applied MATH");
        Assertions.assertEquals("Applied Math", department.getDepartmentName());
        department.setDepartmentName("Math!");                                     // invalid, unchanged
        Assertions.assertEquals("Applied Math", department.getDepartmentName());
    }
}