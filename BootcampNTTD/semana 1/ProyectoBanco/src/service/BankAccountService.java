package service;

import domain.AccountType;
import domain.BankAccount;
import domain.Customer;

import java.util.*;
import java.util.stream.Collectors;

public class BankAccountService {
    private final ArrayList<BankAccount> accounts = new ArrayList<>();
    private final CustomerService customerService;
    private final Scanner scanner = new Scanner(System.in).useDelimiter("\r?\n");

    public BankAccountService(CustomerService customerService) {
        this.customerService = customerService;
    }

    public void openBankAccount() {
        Customer customer;
        while (true) {
            System.out.println("Ingrese su DNI: ");
            String dni = scanner.next().trim();
            Optional<Customer> optionalCustomer = customerService.findCustomerByDni(dni);
            if (optionalCustomer.isEmpty()) {
                System.out.println("No existe, intente nuevamente.");
                continue;
            }
            customer = optionalCustomer.get();
            break;
        }

        String accountNumber = generateAccountNumber();
        AccountType accountType = chooseAccountType();
        BankAccount account = new BankAccount(customer, accountNumber, 0.0, accountType);

        accounts.add(account);
        System.out.println("Cuenta registrada, con DNI: "
                + customer.getDni()
                + " con número de cuenta: "
                + account.getAccountNumber());

    }

    private BankAccount findAccountByDniAndType(String dni, AccountType type) {
        return accounts.stream()
                .filter(a -> a.getCustomer() != null
                        && dni.equals(a.getCustomer().getDni())
                        && a.getAccountType() == type)
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException(
                        "No se encontró ninguna cuenta de tipo " + type + " para el DNI: " + dni));
    }


    //
    public List<Customer> getAllCustomersWithAccount() {
        return accounts.stream()
                .map(BankAccount::getCustomer)
                .filter(Objects::nonNull)
                .distinct()
                .collect(Collectors.toList());
    }

    public double deposit(String dni, AccountType type, double amount) {
        BankAccount account = findAccountByDniAndType(dni, type);

        if (amount <= 0)
            throw new IllegalArgumentException("El monto a depositar debe ser positivo.");

        account.setBalance(Double.valueOf(account.getBalance() + amount));
        return account.getBalance();
    }

    /**
     * Realiza un retiro, respetando las reglas de saldo según el tipo de cuenta.
     */
    public double withdraw(String dni, double amount) {
        BankAccount account = findAccountByDni(dni);

        if (amount <= 0)
            throw new IllegalArgumentException("El monto a retirar debe ser positivo.");

        double newBalance = account.getBalance() - amount;

        if (account.getAccountType() == AccountType.AHORROS && newBalance < 0)
            throw new IllegalArgumentException("Las cuentas de ahorro no permiten saldo negativo.");

        if (account.getAccountType() == AccountType.CORRIENTE && newBalance < -500.00)
            throw new IllegalArgumentException("Las cuentas corrientes no pueden exceder el sobregiro de -500.00.");

        account.setBalance(Double.valueOf(newBalance));
        return account.getBalance();
    }

    /**
     * Consulta el saldo de la cuenta bancaria de un cliente por su DNI.
     */
    public double checkBalance(String dni, AccountType type) {
        BankAccount account = findAccountByDniAndType(dni, type);
        return account.getBalance();
    }

    /**
     * Busca una cuenta bancaria por el DNI del cliente.
     */
    private BankAccount findAccountByDni(String dni) {
        return accounts.stream()
                .filter(a -> a.getCustomer() != null && dni.equals(a.getCustomer().getDni()))
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException(
                        "No se encontró ninguna cuenta ahorro o corriente para el DNI: " + dni));
    }

    private String generateAccountNumber() {
        //UUID: Identificador Único Universal
        return UUID.randomUUID().toString().substring(0, 10).toUpperCase();
    }

    private AccountType chooseAccountType() {
        while (true) {
            System.out.print("Seleccione el tipo de cuenta (1 = AHORROS, 2 = CORRIENTE): ");
            String option = scanner.nextLine().trim();
            switch (option) {
                case "1":
                    return AccountType.AHORROS;
                case "2":
                    return AccountType.CORRIENTE;
                default:
                    System.out.println("Opción inválida. Intente nuevamente.");
            }
        }
    }
}



