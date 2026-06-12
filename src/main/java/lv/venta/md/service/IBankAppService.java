package lv.venta.md.service;


import lv.venta.md.model.*;
import lv.venta.md.model.Enums.AddressCity;
import lv.venta.md.model.Enums.TransactionScheduling;



import java.util.ArrayList;

public interface IBankAppService {
    public abstract ArrayList<BankAccount> select_all_bank_accounts_by_client_code(String client_code) throws Exception;

    public abstract ArrayList<Employee> select_all_active_employees_for_large_transaction_with_limit(int approval_limit) throws Exception;

    public abstract ArrayList<BaseTransaction> select_all_transactions_where_amount_larger_than(float amount) throws Exception;

    public abstract ArrayList<Client> select_all_clients_from_city(AddressCity city) throws Exception;

    public abstract ArrayList<LargeTransaction> select_all_large_transactions_for_employee_today(String person_code) throws Exception;

    public abstract void change_employee_for_large_transaction(Employee employee, LargeTransaction large_transaction) throws Exception;

    public abstract float calculate_average_amount_today() throws Exception;

    public abstract void insert_new_transaction_for_client(Client client, BaseTransaction transaction, BankAccount receiver_id) throws Exception;

    public abstract void insert_new_automatic_transaction_for_client(Client client, TransactionScheduling schedule_type, BaseTransaction transaction, BankAccount receiver_id, String title) throws Exception;

    public abstract void insert_new_large_transaction_for_client(Client client, Employee employee, BaseTransaction transaction, BankAccount receiver_id) throws Exception;

    public abstract LargeTransaction find_large_transaction_by_id(long large_transaction_id) throws Exception;

}
