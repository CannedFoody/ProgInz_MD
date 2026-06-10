package lv.venta.md.Repo;

import lv.venta.md.model.Transaction;
import org.springframework.data.repository.CrudRepository;

public interface ITransactionRepo extends CrudRepository<Transaction, Long> {
}
