public class pruebaProducto {
    public static void main(String[] args) {
        Producto p1 = new Producto("KS239DKD9DD9", "Descripción detallada del producto.", 50, 50000);

        // Pruebas de funcionamiento
        System.out.println(p1.getCodigo());
        System.out.println(p1.getDescripcion());
        System.out.println(p1.getCantidad());
        System.out.println(p1.getPrecioUnitario());
        // Ingresando datos inválidos
        p1.setCodigo("");
        p1.setDescripcion("");
        p1.setCantidad(-23);
        p1.setPrecioUnitario(-3444);
        // Verificando resistencia a admitir datos inválidos
        System.out.println(p1.toString());

        // Probando métodos extra
        System.out.println("");

        p1.aplicarDescuento(51); // Valor invalido
        System.out.println(p1.getPrecioUnitario());
        p1.aplicarDescuento(25); // Dentro del rango válido
        System.out.println(p1.getPrecioUnitario());

        System.out.println("");

        p1.incrementarCantidad(-5); // Invalido
        System.out.println(p1.getCantidad());
        p1.incrementarCantidad(10); // Positivo; Válido
        System.out.println(p1.getCantidad());

        System.out.println("");

        System.out.println("Subtotal: " + p1.calcularSubtotal()); // Calcular a partir de datos ya verificados

        System.out.println("\nProducto 2");
        Producto p2 = new Producto(); // Usar con valores por defecto
        p2.setPrecioUnitarioImpuesto(100000);
        p2.setCantidad(10); // Definir una cantidad diferente a 0 que es la que está por defecto
        System.out.println("Precio Unitario: " + p2.getPrecioUnitario());
        System.out.println("Subtotal: " + p2.calcularSubtotal());
    }
}
