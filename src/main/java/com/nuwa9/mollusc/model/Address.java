package com.nuwa9.mollusc.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.Objects;

@Embeddable
public class Address {

  public Address(AddressBuilder addressBuilder) {
    this.streetLine1 = addressBuilder.streetLine1;
    this.streetLine2 = addressBuilder.streetLine2;
    this.city = addressBuilder.city;
    this.stateProvince = addressBuilder.stateProvince;
    this.postalCode = addressBuilder.postalCode;
    this.countryCode = addressBuilder.countryCode;
  }

  @NotBlank
  @Size(max = 100)
  @Column(name = "street_line1", nullable = false, length = 100)
  private String streetLine1;

  @Size(max = 100)
  @Column(name = "street_line2", length = 100) // Optional (Apartment, Suite, etc.)
  private String streetLine2;

  @NotBlank
  @Size(max = 50)
  @Column(name = "city", nullable = false, length = 50)
  private String city;

  @NotBlank
  @Size(max = 50)
  @Column(name = "state_province", nullable = false, length = 50)
  private String stateProvince;

  @NotBlank
  @Size(max = 20)
  @Column(name = "postal_code", nullable = false, length = 20)
  // VARCHAR safely handles alphanumeric international codes (e.g., UK/Canada)
  private String postalCode;

  @NotBlank
  @Size(max = 2)
  @Column(
      name = "country_code",
      nullable = false,
      length = 2) // ISO 2-letter country code (e.g., US, CA, GB)
  private String countryCode;

  public static class AddressBuilder {
    private String streetLine1;
    private String streetLine2;
    private String city;
    private String stateProvince;
    private String postalCode;
    private String countryCode;

    public AddressBuilder streetLine1(String streetLine1) {
      this.streetLine1 = streetLine1;
      return this;
    }

    public AddressBuilder streetLine2(String streetLine2) {
      this.streetLine2 = streetLine2;
      return this;
    }

    public AddressBuilder city(String city) {
      this.city = city;
      return this;
    }

    public AddressBuilder stateProvince(String stateProvince) {
      this.stateProvince = stateProvince;
      return this;
    }

    public AddressBuilder postalCode(String postalCode) {
      this.postalCode = postalCode;
      return this;
    }

    public AddressBuilder countryCode(String countryCode) {
      this.countryCode = countryCode;
      return this;
    }

    public Address build() {
      return new Address(this);
    }
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }

    if (!(o instanceof Address other)) {
      return false;
    }

    return Objects.equals(this.streetLine1, other.streetLine1)
        && Objects.equals(this.streetLine2, other.streetLine2)
        && Objects.equals(this.city, other.city)
        && Objects.equals(this.stateProvince, other.stateProvince)
        && Objects.equals(this.postalCode, other.postalCode)
        && Objects.equals(this.countryCode, other.countryCode);
  }

  @Override
  public int hashCode() {
    return getClass().hashCode();
  }
}
