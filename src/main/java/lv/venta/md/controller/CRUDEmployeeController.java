package lv.venta.md.controller;

import jakarta.validation.Valid;
import lv.venta.md.model.Employee;
import lv.venta.md.model.Enums.EmployeeStatus;
import lv.venta.md.service.IEmployeeCRUDService;
import lv.venta.md.service.impl.BankAppServiceImplementation;
import lv.venta.md.service.impl.EmployeeCRUDImplementation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/employee/crud")
public class CRUDEmployeeController {

    @Autowired
    EmployeeCRUDImplementation employee_imp;

    @GetMapping("/show/all")
    public String get_controller_all_employees(Model model){
        try {
            model.addAttribute("package", employee_imp.select_all_employees());
            return "employee-show-all-page";
        }
        catch (Exception e){
            model.addAttribute("package", e.getMessage());
            return "error-page";
        }
    }

    @GetMapping("/show/all/{id}")
    public String get_controller_employee_by_id(@PathVariable(name="id") long id, Model model){
        try {
            model.addAttribute("package", employee_imp.select_employee_by_id(id));
            return "employee-show-one-page";
        }
        catch (Exception e){
            model.addAttribute("package", e.getMessage());
            return "error-page";
        }
    }

    @GetMapping("/remove/{id}")
    public String get_remove_employee_by_id(@PathVariable(name="id") long id, Model model){
        try {
            employee_imp.delete_employee_by_id(id);
            model.addAttribute("package", employee_imp.select_all_employees());
            return "employee-show-all-page";
        }
        catch (Exception e){
            model.addAttribute("package", e.getMessage());
            return "error-page";
        }
    }

    @GetMapping("/add")
    public String post_add_employee(Model model){
        try {
            model.addAttribute("package", new Employee());
            model.addAttribute("statuses", EmployeeStatus.values());
            return "employee-add-page";
        }
        catch (Exception e){
            model.addAttribute("package", e.getMessage());
            return "error-page";
        }
    }

    @PostMapping("/add")
    public String post_add_employee_submit(@Valid Employee employee, BindingResult result, Model model){
        if(result.hasErrors()){
            return "employee-add-page";
        }
        else{
            try{
                employee_imp.insert_new_employee(employee);
                return "redirect:/employee/crud/show/all";
            }
            catch(Exception e){
                model.addAttribute("package", e.getMessage());
                return "error-page";
            }
        }
    }

    @GetMapping("/update/{id}")
    public String post_update_employee(@PathVariable(name = "id") long id, Model model){
        try{
            model.addAttribute("package", employee_imp.select_employee_by_id(id));
            model.addAttribute("statuses", EmployeeStatus.values());
            return "employee-update-page";
        }
        catch (Exception e){
            model.addAttribute("package", e.getMessage());
            return "error-page";
        }
    }

    @PostMapping("/update/{id}")
    public String post_update_employee_submit(@PathVariable(name="id") long id, Employee employee, Model model){
        try{
            employee_imp.update_employee_by_id(id, employee.getStatus());
            return "redirect:/employee/crud/employee-show-all-page";
        }
        catch(Exception e){
            model.addAttribute("package", e.getMessage());
            return "error-page";
        }
    }
}
