public class EmpleadoVentas extends Empleado{
    private double totalVentas;
    private int comision;

    public EmpleadoVentas() {
    }

    public EmpleadoVentas(String identificacion, String nombre, int edad, double salarioBase, double totalVentas, int comision) {
        super(identificacion, nombre, edad, salarioBase);
        this.totalVentas = totalVentas;
        this.comision = comision;
    }

    public double getTotalVentas() {
        return totalVentas;
    }

    public void setTotalVentas(double totalVentas) {
        this.totalVentas = totalVentas;
    }

    public int getComision() {
        return comision;
    }

    public void setComision(int comision) {
        this.comision = comision;
    }

    @Override
    public String toString() {
        return super.toString() + "EmpleadoVentas{" +
                "totalVentas=" + totalVentas +
                ", comision=" + comision +
                '}';
    }

    public void mostrarInformacion(){
        System.out.println("Identificacion: " + identificacion );
        System.out.println("Nombre: " + nombre );
        System.out.println("Edad: " + edad );
        System.out.println("Salario Base: " + salarioBase);
        System.out.println("Comision: " + comision);
        System.out.println("Total Ventas: " + totalVentas);
    }
    public double calcularSalarioF() {
        return salarioBase;
    }

    public boolean validarMayor() {
        return edad >= 18;
    }

    public double aumentarSalario() {
        return salarioBase * 1.1; // aumento del 10%
    }

}
