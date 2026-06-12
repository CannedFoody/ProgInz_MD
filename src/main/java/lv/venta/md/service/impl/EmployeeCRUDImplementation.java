package lv.venta.md.service.impl;

import lv.venta.md.Repo.IEmployeeRepo;
import lv.venta.md.Repo.ILargeTransactionRepo;
import lv.venta.md.model.Employee;
import lv.venta.md.model.Enums.EmployeeStatus;
import lv.venta.md.model.LargeTransaction;
import lv.venta.md.service.IEmployeeCRUDService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.ArrayList;

@Service
public class EmployeeCRUDImplementation implements IEmployeeCRUDService {

    @Autowired
    private IEmployeeRepo employee_repo;

    @Autowired
    private ILargeTransactionRepo l_transaction_repo;

    @Override
    public ArrayList<Employee> select_all_employees() throws Exception {
        if(employee_repo.count() == 0){
            throw new Exception("Cannot return employees from an empty employee table...");
        }
        else{
            return (ArrayList<Employee>) employee_repo.findAll();
        }
    }

    @Override
    public Employee select_employee_by_id(long employee_id) throws Exception {
        try{
            is_employee_id_valid(employee_id);
        }
        catch(Exception e){
            e.printStackTrace();
        }

        return employee_repo.findById(employee_id).get();
    }

    @Override
    public void delete_employee_by_id(long employee_id) throws Exception {
        try{
            is_employee_id_valid(employee_id);
        }
        catch(Exception e){
            e.printStackTrace();
        }

        ArrayList<LargeTransaction> l_transactions = (ArrayList<LargeTransaction>) l_transaction_repo.findAll();
        for(LargeTransaction l_trans : l_transactions){
//            This is really weird, gotta fix later. Todo
//            if(l_trans.getEmployeeId().getEmployeeId() == employee_id){
//                l_transaction_repo.delete(l_trans);
//            }
        }

        employee_repo.deleteById(employee_id);
    }

    @Override
    public void insert_new_employee(Employee employee) throws Exception {
        if(employee == null){
            throw new Exception("Employee object is null...");
        }

        employee_repo.save(employee);
    }

    @Override
    public void update_employee_by_id(long employee_id, EmployeeStatus new_status) throws Exception {
        if(new_status == null){
            throw new Exception("Passed employee status is null...");
        }

        try{
            is_employee_id_valid(employee_id);
        }
        catch(Exception e){
            e.printStackTrace();
        }

        Employee employee_to_edit = employee_repo.findById(employee_id).get();

        employee_repo.delete(employee_to_edit);

        employee_to_edit.setStatus(new_status);

        employee_repo.save(employee_to_edit);
    }

    private void is_employee_id_valid(long employee_id) throws Exception{
        if(employee_id < 1){
            throw new Exception("Please enter a valid employee id...");
        }

        if(employee_repo.count() == 0){
            throw new Exception("Cannot return employees from an empty employee table...");
        }

        if(employee_repo.existsById(employee_id) == false){
            throw new Exception("The employee with this id does not exist...");
        }
    }
}
