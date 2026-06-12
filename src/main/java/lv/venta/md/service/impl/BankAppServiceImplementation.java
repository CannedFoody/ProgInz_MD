package lv.venta.md.service.impl;

import lv.venta.md.repo.*;
import lv.venta.md.model.*;
import lv.venta.md.model.Enums.*;

import lv.venta.md.service.IBankAppService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;

@Service
public class BankAppServiceImplementation implements IBankAppService {

    @Autowired
    private IClientRepo client_repo;

    @Autowired
    private IEmployeeRepo employeeRepo;

    @Autowired
    private ILargeTransactionRepo l_transaction_repo;

    @Autowired
    private IAutomaticTransactionRepo a_transaction_repo;

    @Autowired
    private ITransactionRepo transaction_repo;

    @Autowired
    private IBankAccountRepo bank_repo;

    @Override
    public ArrayList<BankAccount> select_all_bank_accounts_by_client_code(String client_code) throws Exception {
        if(bank_repo.count() == 0){
            throw new Exception("There are no bank accounts...");
        }

        if(client_code.isEmpty()){
            throw new Exception("The passed client code is empty...");
        }

        ArrayList<BankAccount> filtered_bank_accounts = new ArrayList<BankAccount>();
        ArrayList<BankAccount> bank_accounts = (ArrayList<BankAccount>) bank_repo.findAll();

        for(BankAccount bank_account : bank_accounts){
            if(bank_account.getC_id().getClient_code().equals(client_code)){
                filtered_bank_accounts.add(bank_account);
            }
        }

        if(filtered_bank_accounts.isEmpty()){
            throw new Exception("No bank accounts were found for this client...");
        }

        return filtered_bank_accounts;
    }

    @Override
    public ArrayList<Employee> select_all_active_employees_for_large_transaction_with_limit(int approval_limit) throws Exception {
        if(approval_limit < 1000 || approval_limit > 30000){
            throw new Exception("Approval limit is not a correct value...");
        }

        if(employeeRepo.count() == 0){
            throw new Exception("No employees found...");
        }

        ArrayList<Employee> employees = (ArrayList<Employee>) employeeRepo.findAll();
        ArrayList<Employee> filtered_employees = new ArrayList<Employee>();

        for(Employee employee : employees){
            if(employee.getStatus().equals(EmployeeStatus.active)){
                if(approval_limit <= employee.getApproval_limit()){
                    filtered_employees.add(employee);
                }
            }
        }

        if(filtered_employees.isEmpty()){
            throw new Exception("No employees with the filter were found...");
        }

        return filtered_employees;
    }

    @Override
    public ArrayList<BaseTransaction> select_all_transactions_where_amount_larger_than(float amount) throws Exception {
        if(amount < 1){
            throw new Exception("Not a valid amount...");
        }

        if(transaction_repo.count() == 0 && l_transaction_repo.count() == 0 && a_transaction_repo.count() == 0){
            throw new Exception("No transactions exist...");
        }

        ArrayList<BaseTransaction> filtered_transactions = new ArrayList<BaseTransaction>();
        ArrayList<BaseTransaction> transactions = new ArrayList<BaseTransaction>();

//        If I dont cast it like this, Java doesnt compile. I looked into it and I need to inherit JPARepository not CrudRepository for it to work without the cast, but I dont think that's allowed
        transactions.addAll((Collection<? extends BaseTransaction>) transaction_repo.findAll());
        transactions.addAll((Collection<? extends BaseTransaction>) l_transaction_repo.findAll());
        transactions.addAll((Collection<? extends BaseTransaction>) a_transaction_repo.findAll());

        for(BaseTransaction transaction : transactions){
            if(transaction.getAmount() > amount){
                filtered_transactions.add(transaction);
            }
        }

        if(filtered_transactions.isEmpty()){
            throw new Exception("Couldnt find any transactions with amounts larger than the passed amount...");
        }

        return filtered_transactions;
    }

    @Override
    public ArrayList<Client> select_all_clients_from_city(AddressCity city) throws Exception {
        if(city == null){
            throw new Exception("Passed city is null...");
        }

        if(client_repo.count() == 0){
            throw new Exception("Client list is empty...");
        }

        ArrayList<Client> client_list = (ArrayList<Client>) client_repo.findAll();
        ArrayList<Client> filtered_clients = new ArrayList<Client>();

        for(Client client : client_list){
            if(client.getA_id().getCity() == city){
                filtered_clients.add(client);
            }
        }

        if(filtered_clients.isEmpty()){
            throw new Exception("No clients from this city were found...");
        }

        return filtered_clients;
    }

    @Override
    public ArrayList<LargeTransaction> select_all_large_transactions_for_employee_today(String person_code) throws Exception {
        if(person_code.isEmpty()){
            throw new Exception("Invalid person_code passed...");
        }

        if(l_transaction_repo.count() == 0){
            throw new Exception("No large transactions exist...");
        }

        ArrayList<LargeTransaction> filtered_transactions = new ArrayList<LargeTransaction>();
        ArrayList<LargeTransaction> transactions = (ArrayList<LargeTransaction>) l_transaction_repo.findAll();
        ArrayList<Employee> employees = (ArrayList<Employee>) employeeRepo.findAll();

        Employee filtered_employee = null;

        for(Employee employee : employees){
            if(employee.getPerson_code().equals(person_code)){
                filtered_employee = employee;
                break;
            }
        }

        if(filtered_employee == null){
            throw new Exception("Could not find employee with the passed person code...");
        }

        for(LargeTransaction transaction : transactions){
            if(LocalDate.now().isEqual(transaction.getDate_time().toLocalDate()) && transaction.getEmployee_id().equals(filtered_employee)){
                filtered_transactions.add(transaction);
            }
        }

        if(filtered_transactions.isEmpty()){
            throw new Exception("Could not find any transactions today...");
        }

        return filtered_transactions;
    }

    @Override
    public void change_employee_for_large_transaction(Employee employee, LargeTransaction large_transaction) throws Exception {
        if(employee == null || large_transaction == null){
            throw new Exception("The employee or large transaction were passed as null...");
        }

        if(!employeeRepo.existsById(employee.getEmployeeId()) || !l_transaction_repo.existsById(large_transaction.getTransactionId())){
            throw new Exception("Either the employee or transaction do not exist...");
        }

        if(employeeRepo.count() == 0 || l_transaction_repo.count() == 0){
            throw new Exception("No employees or large transactions were found...");
        }

        if(employee.getStatus().equals(EmployeeStatus.on_leave) || employee.getStatus().equals(EmployeeStatus.terminated) || employee.getApproval_limit() < large_transaction.getAmount()){
            throw new Exception("Employee is not eligible for this transaction...");
        }

        ArrayList<LargeTransaction> transactions = (ArrayList<LargeTransaction>) l_transaction_repo.findAll();

        for(LargeTransaction transaction : transactions){
            if(large_transaction.equals(transaction)){
                l_transaction_repo.delete(transaction);
                transaction.setEmployee_id(employee);
                l_transaction_repo.save(transaction);
            }
        }

        if(!l_transaction_repo.findById(large_transaction.getTransactionId()).get().getEmployee_id().equals(employee)){
            throw new Exception("Transaction employee change failed...");
        }
    }

    @Override
    public float calculate_average_amount_today() throws Exception {
        if(transaction_repo.count() == 0 && l_transaction_repo.count() == 0 && a_transaction_repo.count() == 0){
            throw new Exception("No transactions exist...");
        }

        ArrayList<BaseTransaction> transactions = new ArrayList<BaseTransaction>();
        transactions.addAll((Collection<? extends BaseTransaction>) transaction_repo.findAll());
        transactions.addAll((Collection<? extends BaseTransaction>) l_transaction_repo.findAll());
        transactions.addAll((Collection<? extends BaseTransaction>) a_transaction_repo.findAll());

       float total_amount = 0;
       float transaction_count = 0;
       for(BaseTransaction transaction : transactions){
           if(LocalDate.now().isEqual(transaction.getDate_time().toLocalDate())){
               total_amount += transaction.getAmount();
               transaction_count += 1;
           }
       }

       if(total_amount == 0){
           throw new Exception("No transactions were found for today...");
       }

       return total_amount / transaction_count;
    }

    @Override
    public void insert_new_transaction_for_client(Client client, BaseTransaction transaction, BankAccount receiver_id) throws Exception {

        if(bank_repo.count() == 0 || client_repo.count() == 0){
            throw new Exception("No clients or bank accounts exist...");
        }

        if(!client_repo.existsById(client.getClientId()) || !bank_repo.existsById(receiver_id.getBank_id())){
            throw new Exception("Client or recipient does not exist...");
        }

        if(client == null || transaction == null){
            throw new Exception("Client or transaction objects are null...");
        }

        Transaction new_transaction = (Transaction) transaction;

        try{
            transaction.setSender_id(find_client_bank_account(client));
        }
        catch (Exception e){
            e.printStackTrace();
        }

        transaction.setReceiver_id(receiver_id);
        transaction_repo.save(new_transaction);

    }

    @Override
    public void insert_new_automatic_transaction_for_client(Client client, TransactionScheduling schedule_type, BaseTransaction transaction, BankAccount receiver_id, String title) throws Exception {
        if(bank_repo.count() == 0 || client_repo.count() == 0){
            throw new Exception("No clients or bank accounts exist...");
        }

        if(!client_repo.existsById(client.getClientId()) || !bank_repo.existsById(receiver_id.getBank_id())){
            throw new Exception("Client or recipient does not exist...");
        }

        if(schedule_type == null){
            throw new Exception("Automatic transaction schedule type is incorrect...");
        }

        if(!title.matches("^[A-Ža-ž0-9.,()!?-_+=\s]{1,20}$")){
            throw new Exception("Title does not match correct text values...");
        }

        AutomaticTransaction new_transaction = (AutomaticTransaction) transaction;
        new_transaction.setSchedule_type(schedule_type);
        new_transaction.setReceiver_id(receiver_id);
        new_transaction.setTitle(title);

        try{
            new_transaction.setSender_id(find_client_bank_account(client));
        }
        catch (Exception e){
            e.printStackTrace();
        }

        a_transaction_repo.save(new_transaction);

    }

    @Override
    public void insert_new_large_transaction_for_client(Client client, Employee employee, BaseTransaction transaction, BankAccount receiver_id) throws Exception {
        if(bank_repo.count() == 0 || client_repo.count() == 0 || employeeRepo.count() == 0){
            throw new Exception("No clients, employees or  bank accounts exist...");
        }

        if(!client_repo.existsById(client.getClientId()) || !bank_repo.existsById(receiver_id.getBank_id()) || !employeeRepo.existsById(employee.getEmployeeId())){
            throw new Exception("Client, employee or recipient does not exist...");
        }


        LargeTransaction new_transaction = (LargeTransaction) transaction;

        new_transaction.set_accepted(false);
        new_transaction.setEmployee_id(employee);
        new_transaction.setReceiver_id(receiver_id);

        try {
            new_transaction.setSender_id(find_client_bank_account(client));
        }
        catch (Exception e) {
            e.printStackTrace();
        }

        l_transaction_repo.save(new_transaction);
     }

     public LargeTransaction find_large_transaction_by_id(long large_transaction_id) throws Exception{
        if(large_transaction_id < 1){
            throw new Exception("Incorrect ID passed...");
        }

        if(l_transaction_repo.count() == 0){
            throw new Exception("No large transactions exist...");
        }

        return l_transaction_repo.findById(large_transaction_id).get();
     }

    private BankAccount find_client_bank_account(Client client) throws Exception{
        if(bank_repo.count() == 0 || client_repo.count() == 0){
            throw new Exception("Client or bank tables are empty...");
        }

        if(!client_repo.existsById(client.getClientId())){
            throw new Exception("No client exists by that id...");
        }

        ArrayList<BankAccount> bank_accounts = (ArrayList<BankAccount>) bank_repo.findAll();
        BankAccount client_bank_account = null;

        for(BankAccount account : bank_accounts){
            if(account.getC_id().equals(client)){
                client_bank_account = account;
            }
        }

        if(client_bank_account == null){
            throw new Exception("No bank account found tied to this client...");
        }

        return client_bank_account;
    }

}
