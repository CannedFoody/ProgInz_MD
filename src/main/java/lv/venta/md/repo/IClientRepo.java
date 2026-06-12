package lv.venta.md.repo;

import lv.venta.md.model.Client;
import org.springframework.data.repository.CrudRepository;

public interface IClientRepo extends CrudRepository<Client, Long> {
}
