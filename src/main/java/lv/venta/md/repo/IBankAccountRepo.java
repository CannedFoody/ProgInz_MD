package lv.venta.md.repo;

import lv.venta.md.model.BankAccount;
import org.springframework.data.repository.CrudRepository;

public interface IBankAccountRepo extends CrudRepository<BankAccount, Long> {
}
