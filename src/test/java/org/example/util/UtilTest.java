package org.example.util;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class UtilTest {

    @Test
    void testToTitleCase1() {
        Assertions.assertEquals("Yi Wang", Util.toTitleCase("yi wang"));
    }
    @Test
    void testToTitleCase2() {
        Assertions.assertEquals("Computer Science And Math", Util.toTitleCase("COMPUTER SCIENCE AND MATH"));
    }

    @Test
    void testToTitleCase3() {
        Assertions.assertEquals("Hello", Util.toTitleCase("hELLO"));
    }

    @Test
    void testToTitleCase4() {
        Assertions.assertEquals("", Util.toTitleCase(""));
    }

    @Test
    void testToTitleCase5() {
        Assertions.assertNull(Util.toTitleCase(null));
    }
}
