package lv.venta.md.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table
@NoArgsConstructor
@Getter
@Setter
@ToString(callSuper = true)
public class Transaction extends BaseTransaction{
    @Override
    @Max(1000)
    public float getAmount(){
        return super.getAmount();
    }

    public Transaction(float amount, LocalDateTime date_time, String description, BankAccount sender_id, BankAccount receiver_id){
        super(amount, date_time, description, sender_id, receiver_id);
    }
}
