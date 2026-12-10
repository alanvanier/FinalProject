package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ToString
@EqualsAndHashCode
@Getter
public class Address {
    @Setter private int streetNo;
    @Setter private String street;
    @Setter private String city;
    @Setter private Province province;
    private String postalCode;          // custom setter below

    public Address(int streetNo, String street, String city, Province province, String postalCode) {
        if (isPostalCodeValid(postalCode)) {
            this.streetNo = streetNo;
            this.street = street;
            this.city = city;
            this.province = province;
            this.postalCode = postalCode.toUpperCase();
        } else {
            this.streetNo = 0;          // an int cannot be null, 0 is used instead
            this.street = null;
            this.city = null;
            this.province = null;
            this.postalCode = null;
        }
    }

    /**
     * Checks if a postal code is valid, the format must be CDCDCD,
     * where C is a letter and D is a digit, such as A1B2C3
     * @param postalCode the postal code to be checked
     * @return true if the postal code is valid
     */
    public static boolean isPostalCodeValid(String postalCode) {
        if (postalCode == null || postalCode.length() != 6) {
            return false;
        }

        for (int i = 0; i < postalCode.length(); i++) {
            char c = Character.toUpperCase(postalCode.charAt(i));

            if (i % 2 == 0 && !(c >= 'A' && c <= 'Z')) {
                return false;
            }

            if (i % 2 == 1 && !(c >= '0' && c <= '9')) {
                return false;
            }
        }

        return true;
    }

    /**
     * Updates the postal code only if the new postal code is valid
     * @param postalCode the new postal code
     */
    public void setPostalCode(String postalCode) {
        if (isPostalCodeValid(postalCode)) {
            this.postalCode = postalCode.toUpperCase();
        }
    }
}