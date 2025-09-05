import domain.AccountType;
import domain.BankAccount;
import domain.Customer;
import service.BankAccountService;

public class Main {
    public static void main(String[] args) {
        BankAccount = new BankAccount);

        Customer c1 = new Customer("123", "Angie");

        // Crear cuenta
        BankAccount acc1 = service.createBankAccount(c1, "0001", 1000.0, AccountType.AHORROS);

        // Depositar
        service.deposit("0001", 200.0);

        // Retirar
        service.withdraw("0001", 500.0);

        // Ver saldo final
        acc1.checkBalance();
    }
}
