package transporte;

public class Supervisor extends Empleado {
    private int personalACargo;

    public Supervisor(String nombre, String cedula, double salarioBase, int personalACargo) {
        super(nombre, cedula, salarioBase);
        this.personalACargo = personalACargo;
    }

    public int getPersonalACargo() {
        return personalACargo;
    }

    public void setPersonalACargo(int personalACargo) {
        this.personalACargo = personalACargo;
    }

    @Override
    public String describir() {
        return "Soy un supervisor de transporte y gestiono al personal.";
    }

    @Override
    public double calcularPago() {
        return salarioBase * 1.15; // 15% adicional por liderazgo
    }

    public double calcularPago(double bonoExtra) {
        return calcularPago() + bonoExtra;
    }

    public void coordinar() {
        System.out.println("El supervisor está coordinando las operaciones del día.");
    }
}