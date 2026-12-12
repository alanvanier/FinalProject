package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import org.example.util.Util;

import java.util.ArrayList;
import java.util.List;

@EqualsAndHashCode
@Getter
public class Student {
    private String studentId;
    private String studentName;
    @Setter private Gender gender;
    @Setter private Address address;
    @Setter private Department department;
    @EqualsAndHashCode.Exclude private List<Course> registeredCourses;

    @Getter private static int nextId = 1;

    public Student(String studentName, Gender gender, Address address, Department department) {
        this.studentId = String.format("S%06d", nextId++);
        this.studentName = Util.toTitleCase(studentName);
        this.gender = gender;
        this.address = address;
        this.department = department;
        this.registeredCourses = new ArrayList<>();
    }

    /**
     * Registers a course: adds the course to the student, adds the student to the course,
     * and adds a null score for the student to each assignment of the course
     * @param course the course to be registered
     * @return true if the course is registered, false if it was already registered
     */
    public boolean registerCourse(Course course) {
        if (registeredCourses.contains(course)) {
            return false;
        }

        registeredCourses.add(course);
        course.registerStudent(this);
        return true;
    }

    /**
     * Drops a course: removes the course from the student, removes the student from the course,
     * and removes the student's score from each assignment of the course
     * @param course the course to be dropped
     * @return true if the course is dropped, false if it was not registered
     */
    public boolean dropCourse(Course course) {
        if (!registeredCourses.contains(course)) {
            return false;
        }

        int idx = course.getRegisteredStudents().indexOf(this);

        registeredCourses.remove(course);
        course.getRegisteredStudents().remove(this);

        for (Assignment assignment : course.getAssignments()) {
            assignment.getScores().remove(idx);
        }

        return true;
    }

    /**
     * Updates the student name in title case
     * @param studentName the new student name
     */
    public void setStudentName(String studentName) {
        this.studentName = Util.toTitleCase(studentName);
    }

    /**
     * Converts a student to a simple string with only the id, the name and the department name
     * @return the simplified string
     */
    public String toSimplifiedString() {
        return "Student{" +
                "studentId='" + studentId + '\'' +
                ", studentName='" + studentName + '\'' +
                ", departmentName='" + (department == null ? null : department.getDepartmentName()) + '\'' +
                '}';
    }

    @Override
    public String toString() {
        String coursesStr = "[";

        for (int i = 0; i < registeredCourses.size(); i++) {
            Course course = registeredCourses.get(i);
            coursesStr += "{courseId='" + course.getCourseId() + '\'' +
                    ", courseName='" + course.getCourseName() + '\'' +
                    ", departmentName='" +
                    (course.getDepartment() == null ? null : course.getDepartment().getDepartmentName()) +
                    "'}";

            if (i < registeredCourses.size() - 1) {
                coursesStr += ", ";
            }
        }

        coursesStr += "]";

        return "Student{" +
                "studentId='" + studentId + '\'' +
                ", studentName='" + studentName + '\'' +
                ", gender=" + gender +
                ", address=" + address +
                ", department=" + department +
                ", registeredCourses=" + coursesStr +
                '}';
    }
}
