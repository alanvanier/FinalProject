package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class AssignmentTest {

    //  calcAssignmentAvg
    @Test
    void testCalcAssignmentAvg1() {
        Assignment assignment = new Assignment("Exam01", 30);
        assignment.getScores().add(80);
        assignment.getScores().add(90);
        assignment.getScores().add(100);
        Assertions.assertEquals(90, assignment.calcAssignmentAvg(), 0.0001);
    }

    @Test
    void testCalcAssignmentAvg2() {
        Assignment assignment = new Assignment("Exam01", 30);
        assignment.getScores().add(80);
        assignment.getScores().add(null);                   // ignored
        Assertions.assertEquals(80, assignment.calcAssignmentAvg(), 0.0001);
    }

    @Test
    void testCalcAssignmentAvg3() {
        Assignment assignment = new Assignment("Exam01", 30);
        Assertions.assertEquals(0, assignment.calcAssignmentAvg(), 0.0001);
    }

    // generateRandomScore
    @Test
    void testGenerateRandomScore() {
        Assignment assignment = new Assignment("Exam01", 30);
        for (int i = 0; i < 1000; i++) {
            assignment.getScores().add(null);
        }

        assignment.generateRandomScore();

        for (Integer score : assignment.getScores()) {
            Assertions.assertTrue(score != null && score >= 0 && score <= 100);
        }
    }
}
