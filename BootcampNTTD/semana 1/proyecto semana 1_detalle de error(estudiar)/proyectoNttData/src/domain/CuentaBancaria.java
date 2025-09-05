package domain;

//la public class es una clase que es accesible adesde cualquier otro lugar del programa
//es decir que otras clases o subcarpetas pueden acceder a la informacion de public class

// class se usa para crear un plano o plantilla para objetos
// conteniendo sus propiedades(datos) y metodos (comportamiento

public class CuentaBancaria {

    private String numeroCuenta;
    private double saldo;
    private Cliente cliente;
    private TipoDeCuenta tipoDeCuenta;

    // al colocar el private es para que la informacion que estan con private solo puedan ser
    // accedido por la clase donde esta el private
    //reduerza el principio de encapsulamiento
    // el String es una cadena de texto
// recordar que el private String define una variable es decir define cual sera su uso


    public CuentaBancaria(String numeroCuenta, double saldo, Cliente cliente, TipoDeCuenta tipoDeCuenta) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
        this.cliente = cliente;
        this.tipoDeCuenta = tipoDeCuenta;
}
//Los getter and setters se usan unicamente para poder acceder a la informacion de lo que esta con private
    public TipoDeCuenta getTipoDeCuenta() {
        return tipoDeCuenta;
    }

    public void setTipoDeCuenta(TipoDeCuenta tipoDeCuenta) {
        this.tipoDeCuenta = tipoDeCuenta;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;

    }
    @Override
    public String toString() {
        return "cuentaBancaria{" +
                "numeroCuenta='" + numeroCuenta + '\'' +
                ", saldo=" + saldo +
                ", cliente=" + cliente +
                ", tipoDeCuenta=" + tipoDeCuenta +
                '}';
    }
}

