void main() {

    List<Empleado> listEmpleado = new ArrayList<>();
    Scanner teclado= new Scanner(System.in);

    int op = 0;
    do{
        System.out.println("""
                        MENU PRINCIPAL: 
                        1. Empleado.
                        2. Empleado Horas.
                        3. Empleado Ventas.
                        4. Empleado Administrativo.
                        """);
        System.out.print("Ingrese una opción: ");
        op = teclado.nextInt();

        switch (op){
            case 1: {
                System.out.print("""
                    Empleado. 
                    """);
                System.out.print("Digite su Identificación: ");
                String identificacion = teclado.next();
                System.out.print("Escriba su Nombre: ");
                String nombre = teclado.next();
                System.out.print("Ingrese la Edad: ");
                int edad = teclado.nextInt();
                System.out.print("Digite su Salario Base: ");
                double salarioBase = teclado.nextDouble();

                Empleado m1 = new Empleado(identificacion, nombre, edad, salarioBase);
                listEmpleado.add(m1);
                break;
            }
            case 2: {
                System.out.print("""
                Empleado Horas. 
                """);
                System.out.print("Digite su Identificación: ");
                String identificacion = teclado.next();
                System.out.print("Escriba su Nombre: ");
                String nombre = teclado.next();
                System.out.print("Ingrese la Edad: ");
                int edad = teclado.nextInt();
                System.out.print("Digite su Salario Base: ");
                double salarioBase = teclado.nextDouble();
                System.out.print("Horas trabajadas: ");
                double horasTrabajadas = teclado.nextDouble();
                System.out.print("Valor hora: ");
                double valorHora = teclado.nextDouble();

                Empleado m2 = new EmpleadoHoras(identificacion, nombre, edad, salarioBase, horasTrabajadas, valorHora);
                listEmpleado.add(m2);
                break;
            }

            case 3: {
                System.out.print("""
                Empleado Ventas.
                """);
                System.out.print("Digite su Identificación: ");
                String identificacion = teclado.next();
                System.out.print("Escriba su Nombre: ");
                String nombre = teclado.next();
                System.out.print("Ingrese la Edad: ");
                int edad = teclado.nextInt();
                System.out.print("Digite su Salario Base: ");
                double salarioBase = teclado.nextDouble();
                System.out.print("Total De Ventas: ");
                double totalVentas = teclado.nextDouble();
                System.out.print("Comision: ");
                int comision = teclado.nextInt();

                Empleado m3 = new EmpleadoVentas(identificacion, nombre, edad, salarioBase, totalVentas, comision);
                listEmpleado.add(m3);
                break;
            }

            case 4: {
                System.out.print("""
                Empleado Administrativo.
                 """);
                System.out.print("Digite su Identificación: ");
                String identificacion = teclado.next();
                System.out.print("Escriba su Nombre: ");
                String nombre = teclado.next();
                System.out.print("Ingrese la Edad: ");
                int edad = teclado.nextInt();
                System.out.print("Digite su Salario Base: ");
                double salarioBase = teclado.nextDouble();
                System.out.print("Bonificación Fija: ");
                double bonificacionFija = teclado.nextDouble();

                Empleado m4 = new EmpleadoAdministrativo(identificacion, nombre, edad, salarioBase, bonificacionFija);
                listEmpleado.add(m4);
                break;
            }

            default:
                System.out.println("Opción no válida. Intente de nuevo.");
        }
    } while (op != 5);

    System.out.println("Programa finalizado.");


    Empleado e1 = new Empleado("e1060296399", "Mabel", 20, 2000000);

    EmpleadoAdministrativo ea1 = new EmpleadoAdministrativo("ea123456783", "Jorge", 35, 3000000, 3);

    EmpleadoVentas ev1 = new EmpleadoVentas("ev1278548934", "Samuel", 27, 4560000, 67, 6 );

    EmpleadoHoras eh1 = new EmpleadoHoras("eh34567829", "Sara", 28, 7890000, 72, 100000 );

    System.out.println(e1.toString());
    System.out.println(ea1.toString());
    System.out.println(ev1.toString());
    System.out.println(eh1.toString());
}
