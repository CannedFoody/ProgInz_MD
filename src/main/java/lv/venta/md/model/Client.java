package lv.venta.md.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;



@Getter
@NoArgsConstructor
@ToString
@Table
@Entity
public class Client {
    @Column(name = "clientId")
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Setter(value = AccessLevel.NONE)
    @Id
    private long clientId;

    @Setter
    @Column(name = "name")
    @NotNull
    @NotEmpty
    @Pattern(regexp = "[A-Ž]{1}[a-ž]{2,20}([ ]{1}([A-Ž]{1}[a-ž]{2,20}))?")
    private String name;

    @Setter
    @Column(name = "surname")
    @NotNull
    @NotEmpty
    @Pattern(regexp = "[A-Ž]{1}[a-ž]{2,20}([ ]{1}([A-Ž]{1}[a-ž]{2,20}))?")
    private String surname;

    @Setter
    @Column(name = "personCode")
    @NotNull
    @NotEmpty
    @Pattern(regexp = "^[0-9]{6}-[0-9]{5}$")
    private String person_code;

    @Setter
    @Column(name = "email")
    @NotNull
    @NotEmpty
    @Pattern(regexp = "^[A-Za-z0-9.]{1,64}@[a-z]{1,7}.[a-z]{1,3}$")
    private String email;

    @NotEmpty
    @NotNull
    @Column(name = "client_code")
    private String client_code;

    @Setter
    @NotNull
    @ManyToOne
    @JoinColumn(name = "addressId")
    private Address a_id;


    public void setClient_code() {
        this.client_code = getName().charAt(0) + "_" + getSurname().charAt(0) + "_" + getPerson_code();
    }

    public Client(String name, String surname, String person_code, String email, Address a_id){
        setName(name);
        setSurname(surname);
        setPerson_code(person_code);
        setEmail(email);
        setA_id(a_id);
        setClient_code();
    }


}
