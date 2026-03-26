public class EmpleadoAdministrativo extends Empleado {

    private double bonificacionFija;

    public EmpleadoAdministrativo() {
    }

    public EmpleadoAdministrativo(String identificacion, String nombre, int edad, double salarioBase, double bonificacionFija) {
        super(identificacion, nombre, edad, salarioBase);
        this.bonificacionFija = bonificacionFija;
    }

    public double getBonificacionFija() {
        return bonificacionFija;
    }

    public void setBonificacionFija(double bonificacionFija) {
        this.bonificacionFija = bonificacionFija;
    }

    @Override
    public String toString() {
        return super.toString() + "EmpleadoAdministrativo{" +
                "bonificacionFija=" + bonificacionFija +
                '}';
    }


    public void mostrarInformacion(){
        System.out.println("Identificacion: " + identificacion );
        System.out.println("Nombre: " + nombre );
        System.out.println("Edad: " + edad );
        System.out.println("Salario Base: " + salarioBase);
        System.out.println("Bonificacion Fija: " + bonificacionFija);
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