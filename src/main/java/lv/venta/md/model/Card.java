package lv.venta.md.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.sql.Date;

@Setter
@Getter
@NoArgsConstructor
@Table
@Entity
public class Card {
    @Id
    @Column(name = "cardId")
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Setter(value = AccessLevel.NONE)
    private long cardId;

    @Column(name = "cardNumber")
    @Pattern(regexp = "^[0-9]{16}$")
    @NotEmpty
    @NotNull
    private String card_number;

    @Column(name = "cvv")
    @Pattern(regexp = "^[0-9]{3}$")
    @NotNull
    @NotEmpty
    private String cvv;

    @Column(name = "expiryDate")
    @NotEmpty
    @NotNull
    @Future
    private Date expiry_date;

    @Column(name = "active")
    @NotEmpty
    @NotNull
    private boolean active;

    @OneToOne
    @NotNull
    @NotEmpty
    @JoinColumn(name = "bankId")
    private BankAccount b_id;

    public Card(String card_number, String cvv, Date expiry_date, boolean active, BankAccount b_id){
        setCard_number(card_number);
        setCvv(cvv);
        setExpiry_date(expiry_date);
        setActive(active);
        setB_id(b_id);
    }
}
