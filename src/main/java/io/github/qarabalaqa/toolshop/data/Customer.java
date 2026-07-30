package io.github.qarabalaqa.toolshop.data;

public record Customer(
    String firstName,
    String lastName,
    String dateOfBirth,
    String country,
    String postalCode,
    String houseNumber,
    String street,
    String city,
    String state,
    String phone,
    String email,
    String password) {

  public Customer withPassword(String newPassword) {
    return new Customer(
        firstName,
        lastName,
        dateOfBirth,
        country,
        postalCode,
        houseNumber,
        street,
        city,
        state,
        phone,
        email,
        newPassword);
  }
}
