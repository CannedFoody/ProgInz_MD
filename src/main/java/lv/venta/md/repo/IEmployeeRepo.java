package lv.venta.md.repo;

import lv.venta.md.model.Employee;
import org.springframework.data.repository.CrudRepository;

public interface IEmployeeRepo extends CrudRepository<Employee, Long> {
}
