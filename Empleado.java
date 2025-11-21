public class Empleado {
    // Atributos privados (encapsulamiento)
    private int id;
    private String nombre;
    private String puesto;
    private double salario;
    
    // Atributo estático para contar empleados
    private static int totalEmpleados = 0;
    
    // Atributo estático para asignar IDs automáticos
    private static int contadorId = 1;
    
    // Constructor 1: Recibe todos los atributos como parámetros
    public Empleado(int id, String nombre, String puesto, double salario) {
        this.id = id;
        this.nombre = nombre;
        this.puesto = puesto;
        this.salario = salario;
        totalEmpleados++;
    }
    
    // Constructor 2: Recibe solo nombre y puesto (ID automático y salario por defecto)
    public Empleado(String nombre, String puesto) {
        this.id = contadorId++;
        this.nombre = nombre;
        this.puesto = puesto;
        this.salario = 50000.0; // Salario por defecto
        totalEmpleados++;
    }
    
    // Getters
    public int getId() {
        return id;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public String getPuesto() {
        return puesto;
    }
    
    public double getSalario() {
        return salario;
    }
    
    // Setters
    public void setId(int id) {
        this.id = id;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }
    
    public void setSalario(double salario) {
        this.salario = salario;
    }
    
    // Método sobrecargado 1: Actualizar salario por porcentaje
    public void actualizarSalario(double porcentaje) {
        double aumento = this.salario * (porcentaje / 100);
        this.salario += aumento;
        System.out.println("Salario actualizado con un aumento del " + porcentaje + "%. Nuevo salario: $" + this.salario);
    }
    
    // Método sobrecargado 2: Actualizar salario por cantidad fija
    public void actualizarSalario(int cantidadFija) {
        this.salario += cantidadFija;
        System.out.println("Salario actualizado con un aumento de $" + cantidadFija + ". Nuevo salario: $" + this.salario);
    }
    
    // Método toString() para representación legible del objeto
    @Override
    public String toString() {
        return "Empleado{" +
                "ID=" + id +
                ", Nombre='" + nombre + '\'' +
                ", Puesto='" + puesto + '\'' +
                ", Salario=$" + salario +
                '}';
    }
    
    // Método estático para mostrar el total de empleados creados
    public static int mostrarTotalEmpleados() {
        return totalEmpleados;
    }
}