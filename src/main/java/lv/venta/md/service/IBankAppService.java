package lv.venta.md.service;


import lv.venta.md.model.BankAccount;
import lv.venta.md.model.Client;
import lv.venta.md.model.Employee;
import lv.venta.md.model.Enums.AddressCity;
import lv.venta.md.model.LargeTransaction;


import java.util.ArrayList;

public interface IBankAppService {
    public abstract ArrayList<BankAccount> select_all_bank_accounts_by_client_code(String client_code) throws Exception;

    public abstract ArrayList<Employee> select_all_employees_for_large_transaction_with_limit(int approval_limit) throws Exception;

//    public abstract ArrayList

    public abstract ArrayList<Client> select_all_clients_from_city(AddressCity city) throws Exception;

    public abstract ArrayList<LargeTransaction> select_all_large_transactions_for_employee_today(String person_code) throws Exception;

    public abstract void change_employee_for_large_transaction(Employee employee, LargeTransaction large_transaction) throws Exception;

    public abstract float calculate_average_amount_today() throws Exception;


}
