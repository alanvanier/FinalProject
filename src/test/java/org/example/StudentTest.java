package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class StudentTest {

    private Student createStudent() {
        Address address = new Address(1, "Main Street", "Montreal", Province.QC, "A1B2C3");
        Department department = new Department("Computer Science");
        return new Student("john SMITH", Gender.MALE, address, department);
    }

    private Course createCourse() {
        Course course = new Course("Programming", 3, new Department("Computer Science"));
        course.addAssignment("Exam01", 40);
        course.addAssignment("Exam02", 60);
        return course;
    }

    // onstructor
    @Test
    void testConstructor() {
        Student student = createStudent();
        Assertions.assertEquals("John Smith", student.getStudentName());
        Assertions.assertTrue(student.getStudentId().startsWith("S"));
        Assertions.assertEquals(7, student.getStudentId().length());
        Assertions.assertTrue(student.getRegisteredCourses().isEmpty());
    }

    // registerCourse
    @Test
    void testRegisterCourse1() {
        Student student = createStudent();
        Course course = createCourse();

        Assertions.assertTrue(student.registerCourse(course));
        Assertions.assertTrue(student.getRegisteredCourses().contains(course));
        Assertions.assertTrue(course.getRegisteredStudents().contains(student));

        for (Assignment assignment : course.getAssignments()) {
            Assertions.assertEquals(1, assignment.getScores().size());
            Assertions.assertNull(assignment.getScores().get(0));
        }
    }

    @Test
    void testRegisterCourse2() {
        Student student = createStudent();
        Course course = createCourse();

        student.registerCourse(course);
        Assertions.assertFalse(student.registerCourse(course));
        Assertions.assertEquals(1, student.getRegisteredCourses().size());
        Assertions.assertEquals(1, course.getRegisteredStudents().size());
    }

    // dropCourse
    @Test
    void testDropCourse1() {
        Student student = createStudent();
        Course course = createCourse();

        student.registerCourse(course);
        Assertions.assertTrue(student.dropCourse(course));
        Assertions.assertFalse(student.getRegisteredCourses().contains(course));
        Assertions.assertFalse(course.getRegisteredStudents().contains(student));
        Assertions.assertEquals(0, course.getAssignments().get(0).getScores().size());
    }

    @Test
    void testDropCourse2() {
        Student student = createStudent();
        Course course = createCourse();

        Assertions.assertFalse(student.dropCourse(course));
    }

    @Test
    void testDropCourseKeepsOtherScores() {
        Student student1 = createStudent();
        Student student2 = createStudent();
        Course course = createCourse();

        student1.registerCourse(course);
        student2.registerCourse(course);
        course.getAssignments().get(0).getScores().set(0, 50);
        course.getAssignments().get(0).getScores().set(1, 90);

        student1.dropCourse(course);

        Assertions.assertEquals(1, course.getAssignments().get(0).getScores().size());
        Assertions.assertEquals(90, (int) course.getAssignments().get(0).getScores().get(0));
    }

    // toSimplifiedString
    @Test
    void testToSimplifiedString() {
        Student student = createStudent();
        String str = student.toSimplifiedString();
        Assertions.assertTrue(str.contains(student.getStudentId()));
        Assertions.assertTrue(str.contains("John Smith"));
        Assertions.assertTrue(str.contains("Computer Science"));
    }
}
