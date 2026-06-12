package lv.venta.md;

import lv.venta.md.Repo.*;
import lv.venta.md.model.*;
import lv.venta.md.model.Enums.AddressCity;
import lv.venta.md.model.Enums.EmployeeStatus;
import lv.venta.md.model.Enums.TransactionScheduling;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.sql.Date;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;

@SpringBootApplication
public class MdApplication {

    public static void main(String[] args) {
        SpringApplication.run(MdApplication.class, args);
    }

    @Bean
    public CommandLineRunner push_data_to_db(IAddressRepo address_repo, IAutomaticTransactionRepo a_transaction_repo,
                                             IBankAccountRepo bankaccount_repo, ICardRepo card_repo, IClientRepo client_repo,
                                             IEmployeeRepo employee_repo, ILargeTransactionRepo l_transaction_repo, ITransactionRepo transaction_repo) {
        return new CommandLineRunner() {
            @Override
            public void run(String... args) throws Exception {

                Address a1 = new Address(67, "Lapu iela", AddressCity.Rīga);
                Address a2 = new Address(100, "Inženieru iela", AddressCity.Ventspils);
                Address a3 = new Address(50, "Tiltu iela", AddressCity.Rīga);

                address_repo.saveAll(Arrays.asList(a1, a2, a3));

                Employee e1 = new Employee("John", "Smith", "123456-13456", 2000, EmployeeStatus.active);
                Employee e2 = new Employee("Jane", "Doe", "543214-65321", 1000, EmployeeStatus.on_leave);
                Employee e3 = new Employee("Nota", "Realperson", "000000-00000", 3000, EmployeeStatus.terminated);

                employee_repo.saveAll(Arrays.asList(e1, e2, e3));

                Client c1 = new Client("Crazy", "Man", "123455-13456", "testemail@gmail.com", a1);
                Client c2 = new Client("Insane", "Woman", "543859-10945", "cwoamn@hotmail.com", a1);
                Client c3 = new Client("Batshit", "Nuts", "451053-55012", "iaminsane@gmail.com", a2);

                client_repo.saveAll(Arrays.asList(c1, c2, c3));

                BankAccount b1 = new BankAccount(c1, "LV00UNLA1234567890123", 500, true);
                BankAccount b2 = new BankAccount(c2, "LV00UNLA1234567890143", 5000, true);
                BankAccount b3 = new BankAccount(c3, "LV00UNLA1234567890886", 50000, false);

                bankaccount_repo.saveAll(Arrays.asList(b1, b2, b3));

                Card ca1 = new Card("5490123456891245", "456", Date.valueOf(LocalDate.of(2027, 12, 2)), true, b1);
                Card ca2 = new Card("5638591398637212", "678", Date.valueOf(LocalDate.of(2027, 3, 15)), false, b2);
                Card ca3 = new Card("9597029978218234", "435", Date.valueOf(LocalDate.of(2025, 7, 12)), true, b3);

                card_repo.saveAll(Arrays.asList(ca1, ca2, ca3));

                Transaction t1 = new Transaction(400, LocalDateTime.now(), "For food.", b2, b3);
                Transaction t2 = new Transaction(500, LocalDateTime.of(2025, 12, 2, 10, 20, 40), "Testing", b1, b2);
                Transaction t3 = new Transaction(999, LocalDateTime.of(2024, 10, 1, 10, 20, 45), "Happy birthday", b3, b1);

                transaction_repo.saveAll(Arrays.asList(t1, t2, t3));

                AutomaticTransaction at1 = new AutomaticTransaction(10, LocalDateTime.now(), "Heres your daily wage", b1, b3, TransactionScheduling.Daily, "Daily wage");
                AutomaticTransaction at2 = new AutomaticTransaction( 750, LocalDateTime.now(), "Heres your monthly wage", b2, b1, TransactionScheduling.Monthly, "Monthly wage");
                AutomaticTransaction at3 = new AutomaticTransaction( 800, LocalDateTime.now(), "Heres your seasonal bonus", b3, b2, TransactionScheduling.Seasonally, "Bonus");

                a_transaction_repo.saveAll(Arrays.asList(at1, at2, at3));

                LargeTransaction lt1 = new LargeTransaction(10000, LocalDateTime.now(), "Some spending money", b1, b3, e1, true);
                LargeTransaction lt2 = new LargeTransaction(5000, LocalDateTime.of(2025, 2, 20, 20, 10, 50), "Testing ", b3, b2, e3, false);
                LargeTransaction lt3 = new LargeTransaction(500000, LocalDateTime.now(), "To start a new company", b2, b1, e2, true);

                l_transaction_repo.saveAll(Arrays.asList(lt1, lt2, lt3));
            }
        };
    }
}
