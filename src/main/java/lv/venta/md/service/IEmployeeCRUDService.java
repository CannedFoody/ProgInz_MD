package lv.venta.md.service;

import lv.venta.md.model.Employee;
import lv.venta.md.model.Enums.EmployeeStatus;

import java.util.ArrayList;

public interface IEmployeeCRUDService {
    public abstract ArrayList<Employee> select_all_employees() throws Exception;

    public abstract Employee select_employee_by_id(long employee_id) throws Exception;

    public abstract void delete_employee_by_id(long employee_id) throws Exception;

    public abstract void insert_new_employee(Employee employee) throws Exception;

    public abstract void update_employee_by_id(long employee_id, EmployeeStatus new_status) throws Exception;
}
