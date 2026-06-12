package lv.venta.md.controller;

import jakarta.validation.Valid;
import lv.venta.md.model.BankAccount;
import lv.venta.md.model.Client;
import lv.venta.md.model.Enums.AddressCity;
import lv.venta.md.model.Transaction;
import lv.venta.md.repo.IBankAccountRepo;
import lv.venta.md.repo.IClientRepo;
import lv.venta.md.service.impl.BankAppServiceImplementation;
import lv.venta.md.service.impl.EmployeeCRUDImplementation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/bank")
public class BankController {

    @Autowired
    BankAppServiceImplementation bank_imp;

    @Autowired
    EmployeeCRUDImplementation employee_imp;

    @Autowired
    IClientRepo client_repo;

    @Autowired
    IBankAccountRepo bank_repo;

    @GetMapping("/client-code/{code}")
    public String get_all_accounts_by_client_code(@PathVariable(name = "code") String code, Model model){
        try{
            model.addAttribute("package", bank_imp.select_all_bank_accounts_by_client_code(code));
            return "bank-account-by-code";
        }
        catch (Exception e){
            model.addAttribute("package", e.getMessage());
            return "error-page";
        }
    }

    @GetMapping("/large-transaction/employee/limit/{limit}")
    public String get_all_employees_for_l_transaction_limit(@PathVariable(name = "limit") int limit, Model model){
        try{
            model.addAttribute("package", bank_imp.select_all_active_employees_for_large_transaction_with_limit(limit));
            return "active-employee-for-l-transaction-limit";
        }
        catch (Exception e){
            model.addAttribute("package", e.getMessage());
            return "error-page";
        }
    }

    @GetMapping("/transaction/larger/{amount}")
    public String get_all_transactions_with_amount_larger_than(@PathVariable(name = "amount") float amount, Model model){
        try{
            model.addAttribute("package", bank_imp.select_all_transactions_where_amount_larger_than(amount));
            return "transactions-amount-larger-than";
        }
        catch (Exception e){
            model.addAttribute("package", e.getMessage());
            return "error-page";
        }
    }

    @GetMapping("/client/city/{city}")
    public String get_all_clients_from_city(@PathVariable(name = "city") AddressCity city, Model model){
        try{
            model.addAttribute("package", bank_imp.select_all_clients_from_city(city));
            return "clients-from-city";
        }
        catch(Exception e){
            model.addAttribute("package", e.getMessage());
            return "error-page";
        }
    }

    @GetMapping("large-transaction/employee/today/pcode/{person_code}")
    public String get_all_l_transactions_for_employee_today_by_p_code(@PathVariable(name = "person_code") String person_code, Model model){
        try{
            model.addAttribute("package", bank_imp.select_all_large_transactions_for_employee_today(person_code));
            return "l-transactions-for-employee-today";
        }
        catch (Exception e){
            model.addAttribute("package", e.getMessage());
            return "error-page";
        }
    }

    @GetMapping("large-transaction/{l_id}/employee/{e_id}/change")
    public String get_l_transaction_employee_change(@PathVariable(name = "l_id")long transaction_id, @PathVariable(name = "e_id") long employee_id, Model model){
        try{
            bank_imp.change_employee_for_large_transaction(employee_imp.select_employee_by_id(employee_id), bank_imp.find_large_transaction_by_id(transaction_id));
            return "index";
        }
        catch(Exception e){
            model.addAttribute("package", e.getMessage());
            return "error-page";
        }
    }

    @GetMapping("large-transaction/average/today")
    public String get_l_transaction_average_today(Model model){
        try{
            model.addAttribute("package", bank_imp.calculate_average_amount_today());
            return "l-transaction-average-today";
        }
        catch(Exception e){
            model.addAttribute("package", e.getMessage());
            return "error-page";
        }
    }

    @GetMapping("insert/transaction/")
    public String get_insert_new_transaction_for_client(Model model){
        try{
            model.addAttribute("transaction", new Transaction());
            model.addAttribute("clients", client_repo.findAll());
            model.addAttribute("bank_accs", bank_repo.findAll());
            return "make-new-transaction";
        }
        catch(Exception e){
            model.addAttribute("package", e.getMessage());
            return "error-page";
        }
    }

    @PostMapping("insert/transaction/")
    public String post_insert_new_transaction_for_client(@Valid @ModelAttribute Transaction transaction, BindingResult result, Model model, @RequestParam long receiver_id, @RequestParam  long sender_id){
        if(result.hasErrors()){
            return "make-new-transaction";
        }
        else{
            try{
                Client client = client_repo.findById(sender_id).get();
                BankAccount receiver = bank_repo.findById(receiver_id).get();
                bank_imp.insert_new_transaction_for_client(client, transaction, receiver);

                return "index";
            }
            catch(Exception e){
                model.addAttribute("package", e.getMessage());
                return "error-page";
            }
        }

    }
}
