package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class AddressTest {

    // isPostalCodeValid
    @Test
    void testIsPostalCodeValid1() {
        Assertions.assertTrue(Address.isPostalCodeValid("A1B2C3"));
    }

    @Test
    void testIsPostalCodeValid2() {
        Assertions.assertTrue(Address.isPostalCodeValid("h4l3x9"));        // lowercase is accepted
    }

    @Test
    void testIsPostalCodeValid3() {
        Assertions.assertFalse(Address.isPostalCodeValid("A1B2C"));        // too short
    }

    @Test
    void testIsPostalCodeValid4() {
        Assertions.assertFalse(Address.isPostalCodeValid("A1B2C3D"));      // too long
    }

    @Test
    void testIsPostalCodeValid5() {
        Assertions.assertFalse(Address.isPostalCodeValid("1A2B3C"));       // wrong order
    }

    @Test
    void testIsPostalCodeValid6() {
        Assertions.assertFalse(Address.isPostalCodeValid("A1B 2C"));       // space
    }

    @Test
    void testIsPostalCodeValid7() {
        Assertions.assertFalse(Address.isPostalCodeValid(null));
    }

    // constructor
    @Test
    void testConstructorValid() {
        Address address = new Address(821, "Sainte-Croix", "Montreal", Province.QC, "h4l3x9");
        Assertions.assertEquals("H4L3X9", address.getPostalCode());
        Assertions.assertEquals("Montreal", address.getCity());
    }

    @Test
    void testConstructorInvalid() {
        Address address = new Address(821, "Sainte-Croix", "Montreal", Province.QC, "123456");
        Assertions.assertNull(address.getPostalCode());
        Assertions.assertNull(address.getCity());
        Assertions.assertNull(address.getProvince());
    }

    // setPostalCode
    @Test
    void testSetPostalCodeValid() {
        Address address = new Address(1, "Main", "Montreal", Province.QC, "A1B2C3");
        address.setPostalCode("z9y8x7");
        Assertions.assertEquals("Z9Y8X7", address.getPostalCode());
    }

    @Test
    void testSetPostalCodeInvalid() {
        Address address = new Address(1, "Main", "Montreal", Province.QC, "A1B2C3");
        address.setPostalCode("bad");
        Assertions.assertEquals("A1B2C3", address.getPostalCode());        // unchanged
    }
}