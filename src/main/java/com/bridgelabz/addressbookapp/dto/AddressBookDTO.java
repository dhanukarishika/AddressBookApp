package com.bridgelabz.addressbookapp.dto;
import jakarta.validation.constraints.*;
public class AddressBookDTO {
    @NotBlank(message = "Name is required")
    private String name;
    @NotBlank(message = "City is required")
    private String city;
    @NotBlank(message = "Phone is required")
    @Pattern(regexp = "[0-9]{10}", message = "Phone must contain 10 digits")
    private String phone;
    public AddressBookDTO() { }
    public AddressBookDTO(String name, String city, String phone) { this.name = name;
        this.city = city;
        this.phone = phone; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}
