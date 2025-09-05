package servicio;

import domain.CuentaBancaria;
import java.util.ArrayList;

public class CuentaBancariaServicio {
    private ArrayList<CuentaBancaria> cuentas = new ArrayList<>(){
    public void agregarCuenta(CuentaBancaria cuenta){
        cuentas.add(cuenta);

    }
        public void mostrarCuentas() {
            for (CuentaBancaria c : cuentas) {
                if (c.getNumeroCuenta().equals(numero)) {
                    return c;
                }
            }
            return null;
        }
        public void depositar(String numero, double monto) {
            CuentaBancaria cuenta = buscarPorNumero(numero);
            if (cuenta != null) {
                cuenta.depositar(monto);
                System.out.println("Depósito realizado.");
            } else {
                System.out.println("Cuenta no encontrada.");
            }
        }

        public void retirar(String numero, double monto) {
            CuentaBancaria cuenta = buscarPorNumero(numero);
            if (cuenta != null) {
                cuenta.retirar(monto);
            } else {
                System.out.println("Cuenta no encontrada.");
            }
        }
    }