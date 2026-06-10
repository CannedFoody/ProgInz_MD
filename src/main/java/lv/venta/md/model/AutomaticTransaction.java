package lv.venta.md.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import lv.venta.md.model.Enums.TransactionScheduling;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor
@ToString
@Table
@Entity
public class AutomaticTransaction {
    @Id
    @Column(name = "transactionId")
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Setter(value = AccessLevel.NONE)
    private long transactionId;

    @Column(name = "schedule_type")
    @NotEmpty
    @NotNull
    @Enumerated(value = EnumType.STRING)
    @Setter
    private TransactionScheduling schedule_type;

    @Column(name = "amount")
    @Min(1)
    @Max(1000)
    @Setter
    private float amount;


    @Column(name = "dateTime")
//    Not sure wether to put Past or Future here.
    @NotEmpty
    @NotNull
    @Setter
    private LocalDateTime date_time;

    @Column(name = "next_payement_date")
    @NotEmpty
    @NotNull
    private LocalDateTime next_payment_date;

    public void setNext_payment_date(){
        switch (getSchedule_type()){
            case Daily:
                this.next_payment_date = getDate_time().plusDays(1);
                break;
            case Weekly:
                this.next_payment_date = getDate_time().plusWeeks(1);
                break;
            case Monthly:
                this.next_payment_date = getDate_time().plusMonths(1);
                break;
            case BiMonthly:
                this.next_payment_date = getDate_time().plusMonths(2);
                break;
            case Seasonally:
                this.next_payment_date = getDate_time().plusMonths(3);
                break;
            case Yearly:
                this.next_payment_date = getDate_time().plusYears(1);
                break;
        }
    }

    @Column(name = "title")
    @NotNull
    @NotEmpty
    @Setter
    @Pattern(regexp = "^[A-Ža-ž0-9.,()!?-_+=[:space:]]{1,20}$")
    private String title;

    @Column(name = "description")
    @NotNull
    @NotEmpty
    @Setter
    @Pattern(regexp = "^[A-Ža-ž0-9.,()!?-_+=[:space:]]{1,40}$")
    private String description;

    @OneToOne
    @NotNull
    @NotEmpty
    @JoinColumn(name = "bankId")
    @Setter
    private BankAccount sender_id;

    @OneToOne
    @NotNull
    @NotEmpty
    @JoinColumn(name = "bankId")
    @Setter
    private BankAccount receiver_id;

    public AutomaticTransaction(TransactionScheduling schedule_type, float amount, LocalDateTime date_time, String title, String description, BankAccount sender_id, BankAccount receiver_id){
        setSchedule_type(schedule_type);
        setAmount(amount);
        setDate_time(date_time);
        setTitle(title);
        setDescription(description);
        setSender_id(sender_id);
        setReceiver_id(receiver_id);
        setNext_payment_date();
    }
}
