// PASO 1: Crear la superclase Empleado
class Empleado {
    protected String nombre;
    protected double salarioBase;

    public Empleado(String nombre, double salarioBase) {
        this.nombre = nombre;
        this.salarioBase = salarioBase;
    }

    // Método que será sobrescrito por las clases hijas
    public double calcularSalario() {
        return salarioBase;
    }
}

// PASO 2: Crear clase hija EmpleadoTiempoCompleto
class EmpleadoTiempoCompleto extends Empleado {

    public EmpleadoTiempoCompleto(String nombre, double salarioBase) {
        super(nombre, salarioBase);
    }

    // PASO 4: Sobrescribir el método para aplicar polimorfismo
    @Override
    public double calcularSalario() {
        // Tiempo completo no tiene extras, solo salario base
        return salarioBase;
    }
}

// PASO 2: Crear clase hija EmpleadoPorHoras
class EmpleadoPorHoras extends Empleado {
    private int horasTrabajadas;
    private double valorHora;

    public EmpleadoPorHoras(String nombre, double salarioBase, int horasTrabajadas, double valorHora) {
        super(nombre, salarioBase);
        this.horasTrabajadas = horasTrabajadas;
        this.valorHora = valorHora;
    }

    // Sobrescribir método para aplicar polimorfismo
    @Override
    public double calcularSalario() {
        return salarioBase + (horasTrabajadas * valorHora);
    }
}

// PASO 3: Clase principal para ejecutar
public class Main {
    public static void main(String[] args) {

        // PASO 5: Crear objetos de diferentes clases hijas con tipo Empleado → polimorfismo
        Empleado emp1 = new EmpleadoTiempoCompleto("Laura", 1200000);
        Empleado emp2 = new EmpleadoPorHoras("Carlos", 500000, 40, 20000);

        // PASO 6: Llamar al mismo método, obteniendo resultados diferentes
        System.out.println(emp1.nombre + " gana: $" + emp1.calcularSalario());
        System.out.println(emp2.nombre + " gana: $" + emp2.calcularSalario());
    }
}
