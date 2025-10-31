package transporte;

public class Mecanico extends Empleado {
    private int vehiculosRevisados;

    public Mecanico(String nombre, String cedula, double salarioBase, int vehiculosRevisados) {
        super(nombre, cedula, salarioBase);
        this.vehiculosRevisados = vehiculosRevisados;
    }

    public int getVehiculosRevisados() {
        return vehiculosRevisados;
    }

    public void setVehiculosRevisados(int vehiculosRevisados) {
        this.vehiculosRevisados = vehiculosRevisados;
    }

    @Override
    public String describir() {
        return "Soy un mecánico y realizo mantenimiento preventivo.";
    }

    @Override
    public double calcularPago() {
        return salarioBase + (vehiculosRevisados * 20000);
    }

    public void repararVehiculo(String placa) {
        System.out.println("El mecánico reparó el vehículo con placa: " + placa);
    }
}