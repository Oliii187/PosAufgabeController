package net.iqconsultancy.exercise.students;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import net.iqconsultancy.exercise.common.valueobjects.CityName;
import net.iqconsultancy.exercise.common.valueobjects.CountryCode;
import net.iqconsultancy.exercise.common.valueobjects.HouseNumber;
import net.iqconsultancy.exercise.common.valueobjects.PostalAddress;
import net.iqconsultancy.exercise.common.valueobjects.PostalCode;
import net.iqconsultancy.exercise.common.valueobjects.StreetName;

public record PostalAddressDto(
        @NotBlank @Size(max = StreetName.MAX_LENGTH) String street,
        @Size(max = HouseNumber.MAX_LENGTH) String houseNumber,
        @NotBlank @Size(max = PostalCode.MAX_LENGTH) String postalCode,
        @NotBlank @Size(max = CityName.MAX_LENGTH) String city,
        @NotBlank @Size(min = CountryCode.LENGTH, max = CountryCode.LENGTH) String countryCode
) {

    public static PostalAddressDto from(PostalAddress address) {
        return new PostalAddressDto(
                address.street().value(),
                address.houseNumber() == null ? null : address.houseNumber().value(),
                address.postalCode().value(),
                address.city().value(),
                address.countryCode().value());
    }

    public PostalAddress toPostalAddress() {
        return new PostalAddress(
                new StreetName(street),
                houseNumber == null || houseNumber.isBlank() ? null : new HouseNumber(houseNumber),
                new PostalCode(postalCode),
                new CityName(city),
                new CountryCode(countryCode));
    }
}
