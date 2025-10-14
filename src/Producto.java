public class Producto {
    private String codigo;
    private String descripcion;
    private int cantidad;
    private double precioUnitario;

    // Constructor sin parametros
    public Producto(){
        this.codigo = "AAAAAAAAA";
        this.descripcion = "Producto";
        this.cantidad = 0;
        this.precioUnitario = 0;
    }

    // Constructor con parametros y validación
    public Producto(String codigo, String descripcion, int cantidad, double precioUnitario) {
        if (codigo.isEmpty()) {
            System.out.println("Código no puede estar vacío.");
            this.codigo = "AAAAAAAAA";
        } else {
            this.codigo = codigo;
        }

        if (descripcion.isEmpty()) {
            System.out.println("Descripción no puede estar vacío.");
            this.descripcion = "Producto";
        } else {
            this.descripcion = descripcion;
        }

        if (cantidad < 0) {
            System.out.println("Cantidad no puede ser negativa.");
            this.cantidad = 0;
        } else {
            this.cantidad = cantidad;
        }

        if (precioUnitario < 0) {
            System.out.println("Precio unitario no puede ser negativo.");
            this.precioUnitario = 0;
        } else {
            this.precioUnitario = precioUnitario;
        }
    }

    // GETTERS
    public String getCodigo() {
        return codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    // SETTERS CON VALIDACION
    public void setCodigo(String codigo){
        if (codigo.isEmpty()) {
            System.out.println("Código no puede estar vacío.");
        } else {
            this.codigo = codigo;
        }
    }

    public void setDescripcion(String descripcion){
        if (descripcion.isEmpty()) {
            System.out.println("Descripción no puede estar vacío.");
        } else {
            this.descripcion = descripcion;
        }
    }

    public void setCantidad(int cantidad){
        if (cantidad < 0) {
            System.out.println("Cantidad no puede ser negativa.");
        } else {
            this.cantidad = cantidad;
        }
    }

    public void setPrecioUnitario(double precioUnitario){
        if (precioUnitario < 0) {
            System.out.println("Precio unitario no puede ser negativo.");
        } else {
            this.precioUnitario = precioUnitario;
        }
    }

    // Precio unitario con impuesto
    public void setPrecioUnitarioImpuesto(double precioUnitario){
        if (precioUnitario < 0) {
            System.out.println("Precio unitario no puede ser negativo.");
        } else {
            this.precioUnitario = precioUnitario + (precioUnitario * 8 / 100);
        }
    }

    // metodos extras
    public double calcularSubtotal(){
        return cantidad * precioUnitario;
    }

    public void aplicarDescuento(double porcentaje){
        if (porcentaje < 50 && porcentaje > 0){
            this.precioUnitario *= porcentaje / 100;
        } else {
            System.out.println("Porcentaje no puede ser menor a 0 o mayor a 50.");
        }
    }

    public void incrementarCantidad(int valor){
        if (valor > 0){
            cantidad += valor;
        } else {
            System.out.println("Cantidad no puede ser menor a 0");
        }
    }

    public String toString() {
        return "Información del producto" +
                "\nCódigo: " + codigo +
                "\nDescripcion: " + descripcion +
                "\nCantidad: " + cantidad +
                "\nPrecio unitario: " + precioUnitario;
    }
}
