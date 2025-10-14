public class CuentaBancaria {
    private String titular;
    private String numeroCuenta;
    private double saldo;

    public CuentaBancaria() {
        this.titular = "XXXXXXXXXXX";
        this.numeroCuenta = "YYYYYYYYYYYY";
        this.saldo = 0;
    }

    public CuentaBancaria(String titular, String numeroCuenta, double saldo) {
        if (titular.length() > 0) {
            this.titular = titular;
        } else {
            System.out.println("El titular de la cuenta no puede estar vacío.");
            this.titular = "XXXXXXXXXXX";
        }

        if (numeroCuenta.length() >= 6) {
            this.numeroCuenta = numeroCuenta;
        } else {
            System.out.println("Número de cuenta no válido, debe tener al menos 6 dígitos.");
            this.numeroCuenta = "YYYYYYYYYYYY";
        }

        if (saldo >= 0) {
            this.saldo = saldo;
        } else {
            System.out.println("Saldo no válido, el saldo no puede ser menor a 0.");
            this.saldo = 0;
        }
    }

    // GETTERS

    public String getTitular(){
        return titular;
    }

    public String getNumeroCuenta(){
        return numeroCuenta;
    }

    public double getSaldo(){
        return saldo;
    }

    // SETTERS CON VALIDACIONES

    public void setTitular(String titular){
        if (titular.length() > 0) {
            this.titular = titular;
        } else {
            System.out.println("Titular no puede estar vacío.");
        }
    }

    public void setNumeroCuenta(String numeroCuenta){
        if (numeroCuenta.length() >= 6){
            this.numeroCuenta = numeroCuenta;
        } else {
            System.out.println("Número de cuenta debe tener 6 digitos al menos.");
        }
    }

    public void setSaldo(double saldo){
        if (saldo >= 0){
            this.saldo = saldo;
        } else {
            System.out.println("Saldo no puede ser menor a 0.");
        }
    }

    public void setSaldoSobreGiro(double saldo){
        // Permitir saldos con sobregiro de -50 máximo
        if (saldo + 50 >= 0){
            this.saldo = saldo;
        } else {
            System.out.println("Saldo no puede ser menor a -50.");
        }
    }

    // METODOS

    public void depositar(double monto) {
        if (monto > 0) {
            this.saldo += monto;
        } else {
            System.out.println("Monto no puede ser menor a 0.");
        }
    }

    public void retirar(double monto) {
        if (monto < saldo) {
            saldo -= monto;
        } else {
            System.out.println("Saldo insuficiente.");
        }
    }

    public void retirarSobreGiro(double monto) {
        // Versión de retirar que permite un sobregiro de -50 como máximo
        if (monto < saldo + 50) {
            saldo -= monto;
        } else {
            System.out.println("Saldo insuficiente.");
        }
    }

    public String toString() {
        return "Información sobre la cuenta:"
                + "\nTitular: " + titular
                + "\nNúmero de cuenta: " + numeroCuenta
                + "\nSaldo: " + saldo;
    }
}
