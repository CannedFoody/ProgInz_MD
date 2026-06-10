package lv.venta.md.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import lv.venta.md.model.Enums.AddressCity;

@Setter
@Getter
@NoArgsConstructor
@ToString
@Table
@Entity
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Setter(value=AccessLevel.NONE)
    @Column(name = "addressId")
    private long addressId;

    @Min(1)
    @Max(200)
    @Column(name= "houseNumber")
    private int house_number;

    @NotEmpty
    @NotNull
    @Pattern(regexp = "^[A-Ž]{1}[a-ž]{1,10} [a-ž]{1,10}$")
    @Column(name = "street_house_title")
    private String street_house_title;

    @NotNull
    @NotEmpty
    @Column(name = "city")
    @Enumerated(EnumType.STRING)
    private AddressCity city;

    public Address(int house_number, String street_house_title, AddressCity city){
        setHouse_number(house_number);
        setStreet_house_title(street_house_title);
        setCity(city);
    }
}
