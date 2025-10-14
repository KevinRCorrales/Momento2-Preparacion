public class pruebaCuenta {
    public static void main(String[] args) {
        // Creando cuenta válida
        CuentaBancaria cuenta1 = new CuentaBancaria("Juan", "1234567", 0.0);
        System.out.println("prueba de titular");
        System.out.println(cuenta1.getTitular());
        cuenta1.setTitular("Steven");
        System.out.println(cuenta1.getTitular());

        System.out.println("prueba de saldo depositando");
        cuenta1.depositar(-1); // Monto inválido
        System.out.println(cuenta1.getSaldo());
        cuenta1.depositar(2000); // Monto válido
        System.out.println(cuenta1.getSaldo());

        System.out.println("prueba de saldo retirando");
        cuenta1.retirar(2001); // retirando mas de la cuenta
        System.out.println(cuenta1.getSaldo());
        cuenta1.retirar(1000); // dentro del rango válido
        System.out.println(cuenta1.getSaldo());

        System.out.println("prueba de titular 2");
        cuenta1.setTitular(""); // Intentar titular no válido
        System.out.println(cuenta1.getTitular());

        System.out.println("prueba de numero de cuenta");
        cuenta1.setNumeroCuenta("34"); // Numero cuenta no válido, menos de 6 digitos
        System.out.println(cuenta1.getNumeroCuenta());
        cuenta1.setNumeroCuenta("93939489304893"); // Valido
        System.out.println(cuenta1.getNumeroCuenta());

        System.out.println("prueba de saldo con getter");
        cuenta1.setSaldo(-2); // Saldo no valido
        System.out.println(cuenta1.getSaldo());

        System.out.println("Info de cuenta1");
        System.out.println(cuenta1.toString());

        // prueba con cuenta usando el constructor sin parametros
        System.out.println("\nCuenta sin parametros\n");
        CuentaBancaria cuenta2 = new CuentaBancaria();
        System.out.println("Info de cuenta2");
        System.out.println(cuenta2.toString()); // probar datos génericos

        // prueba con parametros no validos
        System.out.println("\nCuenta con datos inválidos\n");
        CuentaBancaria cuenta3 = new CuentaBancaria("", "", -4);
        System.out.println("Info de cuenta3");
        System.out.println(cuenta3.toString());

        // Probando SobreGiro
        System.out.println("\nSaldo con sobregiro");
        cuenta3.setSaldoSobreGiro(-50);
        System.out.println(cuenta3.getSaldo());
        // Intentar retirar con ambas funciones estando al límite
        cuenta3.retirar(1);
        cuenta3.retirarSobreGiro(1);
        cuenta3.depositar(30); // Deposito de 30 a -50, quedan -20 en saldo
        System.out.println(cuenta3.getSaldo());
        System.out.println("Retiro común (retirar(1))");
        cuenta3.retirar(1); // Intento de retiro común (genera error)
        System.out.println("Retirar con sobregiro más de lo que se puede retirarSobreGiro(30)");
        cuenta3.retirarSobreGiro(30); // Intentar retirar más de lo que se puede
        System.out.println("Retirar dentro del saldo negativo disponible retirarSobreGiro(10)");
        cuenta3.retirarSobreGiro(10); // Retirar dentro del rango de saldo
        System.out.println("Saldo final (debe ser -30): " + cuenta3.getSaldo()); // Ver resultado final
    }
}
