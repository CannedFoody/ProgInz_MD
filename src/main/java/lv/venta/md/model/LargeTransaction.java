package lv.venta.md.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@ToString(callSuper = true)
@Table
@Entity
public class LargeTransaction extends BaseTransaction{
    @Override
    @Min(1000)
    @Max(1000000)
    public float getAmount(){
        return super.getAmount();
    }

    @Column(name = "isAccepted")
    @NotNull
    private boolean is_accepted;

    @OneToOne
    @JoinColumn(name = "employeeId")
    @NotNull
    private Employee employee_id;

    public LargeTransaction(float amount, LocalDateTime date_time, String description, BankAccount sender_id, BankAccount receiver_id, Employee employee_id, boolean is_accepted){
        super(amount, date_time, description, sender_id, receiver_id);
        setEmployee_id(employee_id);
        set_accepted(is_accepted);
    }
}
