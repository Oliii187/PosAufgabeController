package net.iqconsultancy.exercise.common.valueobjects;

import net.iqconsultancy.exercise.common.Guard;

public record PostalAddress(
        StreetName street,
        HouseNumber houseNumber,
        PostalCode postalCode,
        CityName city,
        CountryCode countryCode
) {

    public PostalAddress {
        Guard.notNull(street, "street");
        Guard.notNull(postalCode, "postalCode");
        Guard.notNull(city, "city");
        Guard.notNull(countryCode, "countryCode");
    }
}
