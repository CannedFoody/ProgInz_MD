package lv.venta.md.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import lv.venta.md.model.Enums.TransactionScheduling;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor
@ToString(callSuper = true)
@Table
@Entity
public class AutomaticTransaction extends BaseTransaction{
    @Column(name = "schedule_type")
    @NotNull
    @Enumerated(value = EnumType.STRING)
    @Setter
    private TransactionScheduling schedule_type;

    @Override
    @Max(1000)
    public float getAmount(){
        return super.getAmount();
    }

    @Column(name = "next_payement_date")
    @NotNull
    private LocalDateTime next_payment_date;

    public void setNext_payment_date(){
        switch (getSchedule_type()){
            case Daily:
                this.next_payment_date = super.getDate_time().plusDays(1);
                break;
            case Weekly:
                this.next_payment_date = super.getDate_time().plusWeeks(1);
                break;
            case Monthly:
                this.next_payment_date = super.getDate_time().plusMonths(1);
                break;
            case BiMonthly:
                this.next_payment_date = super.getDate_time().plusMonths(2);
                break;
            case Seasonally:
                this.next_payment_date = super.getDate_time().plusMonths(3);
                break;
            case Yearly:
                this.next_payment_date = super.getDate_time().plusYears(1);
                break;
        }
    }

    @Column(name = "title")
    @NotNull
    @NotEmpty
    @Setter
    @Pattern(regexp = "^[A-Ža-ž0-9.,()!?-_+=\s]{1,20}$")
    private String title;

    public AutomaticTransaction(float amount, LocalDateTime date_time, String description, BankAccount sender_id, BankAccount receiver_id, TransactionScheduling schedule_type, String title){
        super(amount, date_time, description, sender_id, receiver_id);
        setSchedule_type(schedule_type);
        setTitle(title);
        setNext_payment_date();
    }
}
