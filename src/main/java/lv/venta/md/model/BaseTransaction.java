package lv.venta.md.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDateTime;

@Setter
@Getter
@NoArgsConstructor
@ToString
@MappedSuperclass
public class BaseTransaction {
    @Id
    @Column(name = "transactionId")
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Setter(value = AccessLevel.NONE)
    private long transactionId;

    @Column(name = "amount")
    @Min(1)
    @Getter(value = AccessLevel.NONE)
    private float amount;

    public float getAmount(){
        return this.amount;
    }

    @Column(name = "dateTime")
//    Not sure wether to put Past or Future here.
    @NotNull
    private LocalDateTime date_time;

    @Column(name = "description")
    @NotNull
    @NotEmpty
    @Pattern(regexp = "^[A-Ža-ž0-9.,()!?-_+=\s]{1,40}$")
    private String description;

    @OneToOne
    @NotNull
    @JoinColumn(name = "sender_id")
    private BankAccount sender_id;

    @OneToOne
    @NotNull
    @JoinColumn(name = "receiver_id")
    private BankAccount receiver_id;

    public BaseTransaction(float amount, LocalDateTime date_time, String description, BankAccount sender_id, BankAccount receiver_id) {
        setAmount(amount);
        setDate_time(date_time);
        setDescription(description);
        setSender_id(sender_id);
        setReceiver_id(receiver_id);
    }
}
