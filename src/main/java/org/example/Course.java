package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import org.example.util.Util;

import java.util.ArrayList;
import java.util.List;

@EqualsAndHashCode
@Getter
public class Course {
    private String courseId;
    private String courseName;
    @Setter private double credits;
    private Department department;
    private List<Assignment> assignments;
    @EqualsAndHashCode.Exclude private List<Student> registeredStudents;

    @Getter private static int nextId = 1;

    public Course(String courseName, double credits, Department department) {
        String departmentId = (department == null) ? null : department.getDepartmentId();
        this.courseId = String.format("C-%s-%02d", departmentId, nextId++);
        this.courseName = Util.toTitleCase(courseName);
        this.credits = credits;
        this.department = department;
        this.assignments = new ArrayList<>();
        this.registeredStudents = new ArrayList<>();
    }

    /**
     * Checks if the sum of the weights of all assignments equals 100
     * @return true if the sum of weights equals 100
     */
    public boolean isAssignmentWeightValid() {
        double sum = 0;

        for (Assignment assignment : assignments) {
            sum += assignment.getWeight();
        }

        return Math.abs(sum - 100) < 0.0001;
    }

    /**
     * Registers a student: adds the student to the course, adds a null score for the student
     * to each assignment, and adds the course to the student's registered courses
     * @param student the student to be registered
     * @return true if the student is registered, false if the student was already registered
     */
    public boolean registerStudent(Student student) {
        if (registeredStudents.contains(student)) {
            return false;
        }

        registeredStudents.add(student);

        for (Assignment assignment : assignments) {
            assignment.getScores().add(null);
        }

        if (!student.getRegisteredCourses().contains(this)) {
            student.getRegisteredCourses().add(this);
        }

        return true;
    }

    /**
     * Calculates the weighted average score of each student, null scores count as 0
     * @return the weighted average of each student, in the same order as registeredStudents
     */
    public int[] calcStudentsAverage() {
        int[] averages = new int[registeredStudents.size()];

        for (int i = 0; i < registeredStudents.size(); i++) {
            double sum = 0;

            for (Assignment assignment : assignments) {
                Integer score = assignment.getScores().get(i);

                if (score != null) {
                    sum += score * assignment.getWeight() / 100;
                }
            }

            averages[i] = (int) Math.round(sum);
        }

        return averages;
    }

    /**
     * Adds a new assignment to the course, with a null score for each registered student
     * @param assignmentName the name of the assignment
     * @param weight the weight of the assignment
     * @return always true
     */
    public boolean addAssignment(String assignmentName, double weight) {
        Assignment assignment = new Assignment(assignmentName, weight);

        for (int i = 0; i < registeredStudents.size(); i++) {
            assignment.getScores().add(null);
        }

        assignments.add(assignment);
        return true;
    }

    /**
     * Generates random scores for each assignment and each student
     */
    public void generateScores() {
        for (Assignment assignment : assignments) {
            assignment.generateRandomScore();
        }
    }

    /**
     * Displays the scores of the course in a table, with the assignment averages
     * and the weighted average (final score) of each student
     */
    public void displayScores() {
        int[] finalScores = calcStudentsAverage();

        System.out.printf("Course: %s(%s)\n", courseName, courseId);

        System.out.printf("%-20s", "");
        for (Assignment assignment : assignments) {
            System.out.printf("%15s", assignment.getAssignmentName());
        }
        System.out.printf("%15s\n", "Final Score");

        for (int i = 0; i < registeredStudents.size(); i++) {
            System.out.printf("%-20s", registeredStudents.get(i).getStudentName());

            for (Assignment assignment : assignments) {
                Integer score = assignment.getScores().get(i);
                System.out.printf("%15s", score == null ? "-" : score);
            }

            System.out.printf("%15d\n", finalScores[i]);
        }

        System.out.printf("%-20s", "Average");
        for (Assignment assignment : assignments) {
            System.out.printf("%15d", Math.round(assignment.calcAssignmentAvg()));
        }
        System.out.println();
    }

    /**
     * Updates the course name in title case
     * @param courseName the new course name
     */
    public void setCourseName(String courseName) {
        this.courseName = Util.toTitleCase(courseName);
    }

    /**
     * Converts a course to a simple string with only the id, the name, the credits and the department name
     * @return the simplified string
     */
    public String toSimplifiedString() {
        return "Course{" +
                "courseId='" + courseId + '\'' +
                ", courseName='" + courseName + '\'' +
                ", credits=" + credits +
                ", departmentName='" + (department == null ? null : department.getDepartmentName()) + '\'' +
                '}';
    }

    @Override
    public String toString() {
        String studentsStr = "[";

        for (int i = 0; i < registeredStudents.size(); i++) {
            studentsStr += registeredStudents.get(i).toSimplifiedString();

            if (i < registeredStudents.size() - 1) {
                studentsStr += ", ";
            }
        }

        studentsStr += "]";

        return "Course{" +
                "courseId='" + courseId + '\'' +
                ", courseName='" + courseName + '\'' +
                ", credits=" + credits +
                ", departmentName='" + (department == null ? null : department.getDepartmentName()) + '\'' +
                ", assignments=" + assignments +
                ", registeredStudents=" + studentsStr +
                "}\nAssignment weights valid: " + isAssignmentWeightValid();
    }
}
