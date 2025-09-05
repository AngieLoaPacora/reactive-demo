package domain;

import java.util.UUID;

public class BankAccount {

    private Customer customer;
    private String accountNumber;  // número de cuenta única
    private Double balance;
    private AccountType accountType;

    // Constructor con 4 parametros
    public BankAccount(Customer customer, String accountNumber, Double balance, AccountType accountType) {
        this.accountNumber = UUID.randomUUID().toString().substring(0, 8); // identificador único
        this.customer = customer;
        this.balance = balance;
        this.accountType = accountType;
    }

    // Getters y Setters
    public Customer getCustomer() {
        return customer;
    }
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public Double getBalance() {
        return balance;
    }
    public void setBalance(Double balance) {
        this.balance = balance;
    }

    public AccountType getAccountType() {
        return accountType;
    }
    public void setAccountType(AccountType accountType) {
        this.accountType = accountType;
    }

    // Operaciones
    public void deposit(double amount) {
        if (amount <= 0){
            throw new IllegalArgumentException("El depósito debe ser mayor a 0");
        }
        balance += amount;
        System.out.println("Depósito exitoso. Nuevo saldo: " + balance);
    }

    //Retirar dinero
    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("El retiro debe ser mayor a 0");
        }

        if (accountType == AccountType.AHORROS && balance - amount < 0) {
          throw new IllegalArgumentException("Saldo insuficiente en cuenta de ahorros");
            }
        if (accountType == AccountType.CORRIENTE && balance - amount < -500) {
            throw new IllegalArgumentException("Límite de sobregiro (-500) excedido");
            }
    balance -= amount;
        System.out.println("Retiro exitoso. Nuevo saldo: " + balance);
    }

    // Consultar saldo
    public void checkBalance() {
        System.out.println("Saldo de la cuenta " + accountNumber + ": " + balance);
    }

    @Override
    public String toString() {
        return "BankAccount{" +
                "customer=" + customer +
                ", accountNumber='" + accountNumber + '\'' +
                ", balance=" + balance +
                ", accountType=" + accountType +
                '}';
    }
}







