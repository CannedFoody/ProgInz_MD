package lv.venta.md.repo;

import lv.venta.md.model.Address;
import org.springframework.data.repository.CrudRepository;

public interface IAddressRepo extends CrudRepository<Address, Long> {
}
