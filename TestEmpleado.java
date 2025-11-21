public class TestEmpleado {
    public static void main(String[] args) {
        System.out.println(" SISTEMA DE GESTIÓN DE EMPLEADOS \n");
        
        // Instanciar empleados usando el primer constructor (todos los parámetros)
        System.out.println("--- Creando empleados con constructor completo ---");
        Empleado emp1 = new Empleado(100, "Ana García", "Gerente de Ventas", 85000.0);
        Empleado emp2 = new Empleado(101, "Carlos Rodríguez", "Desarrollador Senior", 75000.0);
        
        System.out.println(emp1);
        System.out.println(emp2);
        System.out.println();
        
        // Instanciar empleados usando el segundo constructor (solo nombre y puesto)
        System.out.println("--- Creando empleados con constructor simplificado ---");
        Empleado emp3 = new Empleado("María López", "Analista de Datos");
        Empleado emp4 = new Empleado("Juan Martínez", "Diseñador Gráfico");
        
        System.out.println(emp3);
        System.out.println(emp4);
        System.out.println();
        
        // Mostrar total de empleados creados
        System.out.println("--- Total de empleados creados ---");
        System.out.println("Total de empleados: " + Empleado.mostrarTotalEmpleados());
        System.out.println();
        
        // Aplicar método sobrecargado 1: actualizar salario por porcentaje
        System.out.println("--- Actualizando salarios por porcentaje ---");
        emp1.actualizarSalario(10.0); // 10% de aumento
        emp3.actualizarSalario(15.0); // 15% de aumento
        System.out.println();
        
        // Aplicar método sobrecargado 2: actualizar salario por cantidad fija
        System.out.println("--- Actualizando salarios por cantidad fija ---");
        emp2.actualizarSalario(5000); // $5000 de aumento
        emp4.actualizarSalario(3000); // $3000 de aumento
        System.out.println();
        
        // Imprimir información actualizada de todos los empleados
        System.out.println("--- Información actualizada de todos los empleados ---");
        System.out.println(emp1);
        System.out.println(emp2);
        System.out.println(emp3);
        System.out.println(emp4);
        System.out.println();
        
        // Crear un empleado adicional
        System.out.println("--- Agregando un nuevo empleado ---");
        Empleado emp5 = new Empleado("Laura Fernández", "Contadora");
        System.out.println(emp5);
        System.out.println();
        
        // Mostrar total actualizado de empleados
        System.out.println("--- Total final de empleados ---");
        System.out.println("Total de empleados: " + Empleado.mostrarTotalEmpleados());
        System.out.println();
        
        // Demostrar el uso de getters y setters
        System.out.println("--- Demostrando uso de Getters y Setters ---");
        System.out.println("Nombre del empleado 1: " + emp1.getNombre());
        System.out.println("Puesto del empleado 1: " + emp1.getPuesto());
        System.out.println("Cambiando el puesto de " + emp1.getNombre() + "...");
        emp1.setPuesto("Directora de Ventas");
        System.out.println("Nuevo puesto: " + emp1.getPuesto());
        System.out.println(emp1);
    }
}