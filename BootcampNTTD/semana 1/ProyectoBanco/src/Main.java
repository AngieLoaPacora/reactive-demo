import domain.AccountType;
import domain.BankAccount;
import domain.Customer;
import service.BankAccountService;
import service.CustomerService;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        CustomerService customerService = new CustomerService();
        BankAccountService bankAccountService = new BankAccountService(customerService);
        Scanner scanner = new Scanner(System.in).useDelimiter("\r?\n");

        Customer cliente = new Customer("12345678", "Pepito", "Pérez", "correo@correo.com");
        BankAccount account = new BankAccount(cliente, "1234567890", 200.0, AccountType.AHORROS);

        System.out.println(cliente);
        System.out.println(account);


        int option;

        do {
            System.out.println("\n===== MENÚ PRINCIPAL =====");
            System.out.println("1. Registrar cliente");
            System.out.println("2. Buscar cliente por DNI");
            System.out.println("3. Abrir cuenta bancaria");
            System.out.println("4. Depositar dinero");
            System.out.println("5. Retirar dinero");
            System.out.println("6. Consultar saldo");
            System.out.println("7. Listar Clientes");
            System.out.println("8. Listar Cuentas bancarias");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            System.out.print("Ingrese el tipo de cuenta (AHORROS/CORRIENTE): ");
            String typeStr = scanner.nextLine().trim().toUpperCase();
            AccountType type = AccountType.valueOf(typeStr);

            double newBalance = bankAccountService.deposit(dni, type, amount);


            while (!scanner.hasNextInt()) {
                System.out.println("Por favor, ingrese un número válido.");
                scanner.next();
            }
            option = scanner.nextInt();
            scanner.nextLine(); // Limpiar el buffer

            switch (option) {
                case 1:
                    customerService.createCustomer();
                    break;
                case 2:
                    System.out.print("Ingrese el DNI a buscar: ");
                    String dni = scanner.nextLine().trim();
                    Optional<Customer> customerOpt = customerService.findCustomerByDni(dni);
                    if (customerOpt.isPresent()) {
                        System.out.println("Cliente encontrado: " + customerOpt.get());
                    } else {
                        System.out.println("No se encontró ningún cliente con el DNI proporcionado.");
                    }
                    break;
                case 3:
                    bankAccountService.openBankAccount();
                    break;
                case 4:
                    System.out.print("Ingrese el DNI del cliente: ");
                    dni = scanner.nextLine().trim();
                    System.out.print("Ingrese el monto a depositar: ");
                    double amount = scanner.nextDouble();
                    scanner.nextLine(); // Limpiar el buffer
                    try {
                        double newBalance = bankAccountService.deposit(dni, amount);
                        System.out.println("Depósito realizado. Saldo actual: " + newBalance);
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 5:
                    System.out.print("Ingrese el DNI del cliente: ");
                    dni = scanner.nextLine().trim();
                    System.out.print("Ingrese el monto a retirar: ");
                    amount = scanner.nextDouble();
                    scanner.nextLine(); // Limpiar el buffer
                    try {
                        double newBalance = bankAccountService.withdraw(dni, amount);
                        System.out.println("Retiro realizado. Saldo actual: " + newBalance);
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                    case 6:
                    System.out.print("Ingrese el DNI del cliente: ");
                    dni = scanner.nextLine().trim();
                    try {
                        double balance = bankAccountService.checkBalance(dni);
                        System.out.println("El saldo de la cuenta es: " + balance);
                    } catch (Exception e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 7:
                    customerService.getAllCustomers().forEach(System.out::println);
                    break;
                case 8:
                    List<Customer> customersWithAccount = bankAccountService.getAllCustomersWithAccount();
                    if (customersWithAccount.isEmpty())
                        System.out.println("No hay Clientes con cuentas bancarias");
                    else
                        customersWithAccount.forEach(System.out::println);
                    break;
                case 0:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción no válida. Intente nuevamente.");
            }
        } while (option != 0);

        scanner.close();
    }
}
