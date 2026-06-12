package lv.venta.md.repo;

import lv.venta.md.model.Card;
import org.springframework.data.repository.CrudRepository;

public interface ICardRepo extends CrudRepository<Card, Long> {
}
