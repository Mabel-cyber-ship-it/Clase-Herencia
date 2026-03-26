public class EmpleadoHoras extends Empleado{

    private double horasTrabajadas;
    private double valorHora;


    public EmpleadoHoras() {
    }

    public EmpleadoHoras(String identificacion, String nombre, int edad, double salarioBase, double horasTrabajadas, double valorHora) {
        super(identificacion, nombre, edad, salarioBase);
        this.horasTrabajadas = horasTrabajadas;
        this.valorHora = valorHora;
    }

    public double getHorasTrabajadas() {
        return horasTrabajadas;
    }

    public void setHorasTrabajadas(double horasTrabajadas) {
        this.horasTrabajadas = horasTrabajadas;
    }

    public double getValorHora() {
        return valorHora;
    }

    public void setValorHora(double valorHora) {
        this.valorHora = valorHora;
    }

    @Override
    public String toString() {
        return super.toString() + "EmpleadoHoras{" +
                "horasTrabajadas=" + horasTrabajadas +
                ", valorHora=" + valorHora +
                '}';
    }

    public void mostrarInformacion(){
        System.out.println("Identificacion: " + identificacion );
        System.out.println("Nombre: " + nombre );
        System.out.println("Edad: " + edad );
        System.out.println("Salario Base: " + salarioBase);
        System.out.println("Horas Trabajadas: " + horasTrabajadas);
        System.out.println("Valor Hora: " + valorHora);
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
