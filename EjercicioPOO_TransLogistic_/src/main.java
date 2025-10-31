package transporte;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Empleado[] empleados = new Empleado[3];

        // Ingreso de datos del Conductor
        System.out.println("=== INGRESO DE DATOS DEL CONDUCTOR ===");
        System.out.print("Nombre: ");
        String nombreConductor = scanner.nextLine();
        System.out.print("Cédula: ");
        String cedulaConductor = scanner.nextLine();
        System.out.print("Salario Base: ");
        double salarioConductor = scanner.nextDouble();
        System.out.print("Rutas Asignadas: ");
        int rutasAsignadas = scanner.nextInt();
        scanner.nextLine(); // Limpiar buffer

        empleados[0] = new Conductor(nombreConductor, cedulaConductor, salarioConductor, rutasAsignadas);

        // Ingreso de datos del Mecánico
        System.out.println("\n=== INGRESO DE DATOS DEL MECÁNICO ===");
        System.out.print("Nombre: ");
        String nombreMecanico = scanner.nextLine();
        System.out.print("Cédula: ");
        String cedulaMecanico = scanner.nextLine();
        System.out.print("Salario Base: ");
        double salarioMecanico = scanner.nextDouble();
        System.out.print("Vehículos Revisados: ");
        int vehiculosRevisados = scanner.nextInt();
        scanner.nextLine(); // Limpiar buffer

        empleados[1] = new Mecanico(nombreMecanico, cedulaMecanico, salarioMecanico, vehiculosRevisados);

        // Ingreso de datos del Supervisor
        System.out.println("\n=== INGRESO DE DATOS DEL SUPERVISOR ===");
        System.out.print("Nombre: ");
        String nombreSupervisor = scanner.nextLine();
        System.out.print("Cédula: ");
        String cedulaSupervisor = scanner.nextLine();
        System.out.print("Salario Base: ");
        double salarioSupervisor = scanner.nextDouble();
        System.out.print("Personal a Cargo: ");
        int personalACargo = scanner.nextInt();

        empleados[2] = new Supervisor(nombreSupervisor, cedulaSupervisor, salarioSupervisor, personalACargo);

        scanner.close();

        // Mostrar información de los empleados
        System.out.println("\n=== INFORMACIÓN DE EMPLEADOS ===");
        for (Empleado empleado : empleados) {
            System.out.println("Tipo: " + empleado.getClass().getSimpleName());
            System.out.println("Descripción: " + empleado.describir());
            System.out.println("Salario: $" + empleado.calcularPago());
            System.out.println("------------------------");
        }

        // Probar métodos específicos
        System.out.println("\n=== PRUEBA DE MÉTODOS ESPECÍFICOS ===");

        // Conductor
        Conductor conductor = (Conductor) empleados[0];
        conductor.trabajar();
        conductor.trabajar(8);
        System.out.println(conductor.generarReporte());

        System.out.println("------------------------");

        // Mecánico
        Mecanico mecanico = (Mecanico) empleados[1];
        mecanico.repararVehiculo("ABC123");

        System.out.println("------------------------");

        // Supervisor
        Supervisor supervisor = (Supervisor) empleados[2];
        supervisor.coordinar();
        System.out.println("Salario con bono extra: $" + supervisor.calcularPago(50000));
    }
}