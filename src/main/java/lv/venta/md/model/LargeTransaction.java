package lv.venta.md.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@ToString
@Table
@Entity
public class LargeTransaction {
    @Id
    @Column(name = "transactionId")
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Setter(value = AccessLevel.NONE)
    private long transactionId;

    @Column(name = "amount")
    @Min(1000)
    @Max(1000000)
    private float amount;

    @Column(name = "is_accepted")
    @NotNull
    @NotEmpty
    private boolean is_accepted;

    @Column(name = "date_time")
    @NotNull
    @NotEmpty
    private LocalDateTime date_time;

    @Column(name = "description")
    @Pattern(regexp = "^[A-Ža-ž0-9.,()!?-_+=[:space:]]{1,40}$")
    @NotNull
    @NotEmpty
    private String description;

    @OneToOne
    @JoinColumn(name = "employeeId")
    @NotEmpty
    @NotNull
    private Employee employeeId;

    @OneToOne
    @NotNull
    @NotEmpty
    @JoinColumn(name = "bankId")
    private BankAccount sender_id;

    @OneToOne
    @NotNull
    @NotEmpty
    @JoinColumn(name = "bankId")
    private BankAccount receiver_id;

    public LargeTransaction(float amount, boolean is_accepted, LocalDateTime date_time, String description, Employee employeeId, BankAccount sender_id, BankAccount receiver_id){
        setAmount(amount);
        set_accepted(is_accepted);
        setDate_time(date_time);
        setDescription(description);
        setEmployeeId(employeeId);
        setSender_id(sender_id);
        setReceiver_id(receiver_id);
    }
}
