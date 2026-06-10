package lv.venta.md.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@Table
@Entity
public class BankAccount {
    @Id
    @Column(name = "bankId")
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Setter(value = AccessLevel.NONE)
    private long bank_id;

    @Column(name = "balance")
    @Min(0)
    @Max(Integer.MAX_VALUE)
    private int balance;

    @Column(name = "iban")
    @NotNull
    @NotEmpty
    @Pattern(regexp = "^LV00UNLA[0-9]{13}$")
    private String iban;

    @Column(name = "active")
    @NotEmpty
    @NotNull
    private boolean active;

    @ManyToOne
    @NotNull
    @NotEmpty
    @JoinColumn(name = "clientId")
    private Client c_id;

    public BankAccount(Client c_id, String iban, int balance, boolean active){
        setC_id(c_id);
        setIban(iban);
        setBalance(balance);
        setActive(active);
    }
}
