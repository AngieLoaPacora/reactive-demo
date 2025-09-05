package service;

import domain.AccountType;
import domain.BankAccount;
import domain.Customer;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class BankAccountService {
    private final List<BankAccount> bankAccounts = new ArrayList<>();
    private final CustomerService customerService = new CustomerService();
    private final Scanner scanner = new Scanner(System.in).useDelimiter("\r?\n");
    private Customer Customer;

}
    //Apertura de cuenta - crear cuenta bancaria


    public BankAccount createBankAccount(Customer customer, String accountNumber, Double balance, AccountType accountType) {
        BankAccount account = new BankAccount(customer, accountNumber, balance, typeAccount);
        bankAccounts.add(account);
        return account;

     System.out.println("Numero de cuenta creada con éxito: "+  accountNumber);
}

    //Depositar Dinero
 public void deposit(String accountNumber, double amount){
     Optional<BankAccount> optAccount = bankAccounts.stream()
             .filter(acc -> acc.getAccountNumber().equals(accountNumber))
             .findFirst();

     optAccount.ifPresentOrElse(
             acc -> acc.deposit(amount),
             () -> System.out.println("Cuenta no encontrada: " + accountNumber)
     );
 }

// Retirar
public void withdraw(String accountNumber, double amount) {
    Optional<BankAccount> optAccount = bankAccounts.stream()
            .filter(acc -> acc.getAccountNumber().equals(accountNumber))
            .findFirst();

    optAccount.ifPresentOrElse(
            acc -> acc.withdraw(amount),
            () -> System.out.println("Cuenta no encontrada: " + accountNumber)
    );

}
}