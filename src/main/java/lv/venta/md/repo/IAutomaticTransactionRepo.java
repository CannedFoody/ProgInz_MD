package lv.venta.md.repo;

import lv.venta.md.model.AutomaticTransaction;
import org.springframework.data.repository.CrudRepository;

public interface IAutomaticTransactionRepo extends CrudRepository<AutomaticTransaction, Long> {
}
