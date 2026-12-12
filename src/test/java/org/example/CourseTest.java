package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class CourseTest {

    private Student createStudent() {
        Address address = new Address(1, "Main Street", "Montreal", Province.QC, "A1B2C3");
        return new Student("Jane Doe", Gender.FEMALE, address, new Department("Math"));
    }

    // onstructor
    @Test
    void testConstructor() {
        Department department = new Department("Computer Science");
        Course course = new Course("programming ONE", 3, department);

        Assertions.assertEquals("Programming One", course.getCourseName());
        Assertions.assertTrue(course.getCourseId().startsWith("C-" + department.getDepartmentId() + "-"));
        Assertions.assertEquals(8, course.getCourseId().length());          // e.g. C-D01-01
    }

    // isAssignmentWeightValid
    @Test
    void testIsAssignmentWeightValid1() {
        Course course = new Course("Programming", 3, new Department("Computer Science"));
        course.addAssignment("Assignment01", 30);
        course.addAssignment("Exam01", 70);
        Assertions.assertTrue(course.isAssignmentWeightValid());
    }

    @Test
    void testIsAssignmentWeightValid2() {
        Course course = new Course("Programming", 3, new Department("Computer Science"));
        course.addAssignment("Assignment01", 30);
        course.addAssignment("Exam01", 60);
        Assertions.assertFalse(course.isAssignmentWeightValid());
    }

    @Test
    void testIsAssignmentWeightValid3() {
        Course course = new Course("Programming", 3, new Department("Computer Science"));
        course.addAssignment("A1", 33.3);
        course.addAssignment("A2", 33.3);
        course.addAssignment("A3", 33.4);
        Assertions.assertTrue(course.isAssignmentWeightValid());           // decimals add up to 100
    }

    // registerStudent
    @Test
    void testRegisterStudent1() {
        Course course = new Course("Programming", 3, new Department("Computer Science"));
        course.addAssignment("Exam01", 100);
        Student student = createStudent();

        Assertions.assertTrue(course.registerStudent(student));
        Assertions.assertTrue(course.getRegisteredStudents().contains(student));
        Assertions.assertTrue(student.getRegisteredCourses().contains(course));
        Assertions.assertEquals(1, course.getAssignments().get(0).getScores().size());
    }

    @Test
    void testRegisterStudent2() {
        Course course = new Course("Programming", 3, new Department("Computer Science"));
        Student student = createStudent();

        course.registerStudent(student);
        Assertions.assertFalse(course.registerStudent(student));           // already registered
    }

    // addAssignment
    @Test
    void testAddAssignmentAfterStudents() {
        Course course = new Course("Programming", 3, new Department("Computer Science"));
        course.registerStudent(createStudent());
        course.registerStudent(createStudent());

        Assertions.assertTrue(course.addAssignment("Exam01", 100));
        Assertions.assertEquals(2, course.getAssignments().get(0).getScores().size());
    }

    // calcStudentsAverage
    @Test
    void testCalcStudentsAverage() {
        Course course = new Course("Programming", 3, new Department("Computer Science"));
        course.addAssignment("Assignment01", 40);
        course.addAssignment("Exam01", 60);
        course.registerStudent(createStudent());
        course.registerStudent(createStudent());

        course.getAssignments().get(0).getScores().set(0, 80);     // student 1
        course.getAssignments().get(1).getScores().set(0, 90);
        course.getAssignments().get(0).getScores().set(1, 50);     // student 2
        course.getAssignments().get(1).getScores().set(1, 100);

        int[] expected = {86, 80};      // 80*0.4 + 90*0.6 = 86, 50*0.4 + 100*0.6 = 80
        Assertions.assertArrayEquals(expected, course.calcStudentsAverage());
    }

    //  generateScores
    @Test
    void testGenerateScores() {
        Course course = new Course("Programming", 3, new Department("Computer Science"));
        course.addAssignment("Exam01", 50);
        course.addAssignment("Exam02", 50);
        course.registerStudent(createStudent());
        course.registerStudent(createStudent());

        course.generateScores();

        for (Assignment assignment : course.getAssignments()) {
            for (Integer score : assignment.getScores()) {
                Assertions.assertTrue(score != null && score >= 0 && score <= 100);
            }
        }
    }

    //  toSimplifiedString
    @Test
    void testToSimplifiedString() {
        Course course = new Course("Programming", 3, new Department("Computer Science"));
        String str = course.toSimplifiedString();
        Assertions.assertTrue(str.contains(course.getCourseId()));
        Assertions.assertTrue(str.contains("Programming"));
        Assertions.assertTrue(str.contains("Computer Science"));
    }
}
