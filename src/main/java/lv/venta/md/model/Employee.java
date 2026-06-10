package lv.venta.md.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import lv.venta.md.model.Enums.EmployeeStatus;

@Getter
@Setter
@NoArgsConstructor
@ToString
@Table
@Entity
public class Employee {
    @Column(name="employeeId")
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Setter(value=AccessLevel.NONE)
    private long employeeId;

    @Column(name = "name")
    @NotNull
    @NotEmpty
    @Pattern(regexp = "[A-Ž]{1}[a-ž]{2,20}([ ]{1}([A-Ž]{1}[a-ž]{2,20}))?")
    private String name;

    @Column(name = "surname")
    @NotNull
    @NotEmpty
    @Pattern(regexp = "[A-Ž]{1}[a-ž]{2,20}([ ]{1}([A-Ž]{1}[a-ž]{2,20}))?")
    private String surname;

    @Column(name = "personCode")
    @NotNull
    @NotEmpty
    @Pattern(regexp = "^[0-9]{6}-[0-9]{5}$")
    private String person_code;

    @Column(name = "approvalLimit")
    @Min(1000)
    @Max(30000)
    private int approval_limit;


    @Column(name = "status")
    @NotNull
    @NotEmpty
    @Enumerated(EnumType.STRING)
    private EmployeeStatus status;

    public Employee(String name, String surname, String person_code, int approval_limit, EmployeeStatus status) {
        setName(name);
        setSurname(surname);
        setPerson_code(person_code);
        setApproval_limit(approval_limit);
        setStatus(status);
    }
}
