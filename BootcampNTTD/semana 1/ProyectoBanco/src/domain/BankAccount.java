package domain;

public class BankAccount {
    private Customer customer;
    private String accountNumber;
    private Double balance;
    private AccountType accountType;

    public BankAccount(Customer customer, String accountNumber, Double balance, AccountType accountType) {
        this.customer = customer;
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.accountType = accountType;
    }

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

    @Override
    public String toString() {
        return "BankAccount{" +
                "customer=" + customer +
                ", accountNumber='" + accountNumber + '\'' +
                ", balance=" + balance +
                ", accountType=" + accountType +
                '}';
    }

    public void deposit(double amount){
        if (amount > 0){
            balance  += amount;
            System.out.println("Depostio exitoso,Nuevo saldo= "+ balance);
        }else{
            System.out.println("el monto a depositar debe ser mayor a 0");
        }
    }

    public void withdraw(double amount){
        if(amount > 0 && amount <= balance){
            balance -= amount;
            System.out.println("Retiro exitoso.Nuevo saldo disponible: "+balance);
        }else{
            System.out.println("Saldo insuficiente o monto invalido");
        }

    }


}