package lv.venta.md.Repo;

import lv.venta.md.model.LargeTransaction;
import org.springframework.data.repository.CrudRepository;

public interface ILargeTransactionRepo extends CrudRepository<LargeTransaction, Long> {
}
