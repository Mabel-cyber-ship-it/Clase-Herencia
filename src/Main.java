void main() {
    List<Empleado> listEmpleado = new ArrayList<>();
    Scanner teclado= new Scanner(System.in);

    int op = 0;
    do{
        System.out.println("""
                        MENU PRINCIPAL: 
                        1. Registrar Empleados Administrativos.
                        2. Registrar Empleados Ventas.
                        3. Registrar Empleados Horas.
                        4. Mostrar todo los Empleados.
                        5. Mostrar Empleado por Tipo: 
                        6. Buscar Empleado:
                        """);
        System.out.print("Ingrese una opción: ");
        op = teclado.nextInt();

        switch (op) {
            case 1: {
                System.out.print("""
                        Empleados Administrativos.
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

                Empleado m1 = new EmpleadoAdministrativo(identificacion, nombre, edad, salarioBase, bonificacionFija);
                listEmpleado.add(m1);
                break;
            }

            case 2: {
                System.out.print("""
                        Empleados Ventas.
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

                Empleado m2 = new EmpleadoVentas(identificacion, nombre, edad, salarioBase, totalVentas, comision);
                listEmpleado.add(m2);
                break;

            }

            case 3: {
                System.out.print("""
                        Empleados Horas. 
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

                Empleado m3 = new EmpleadoHoras(identificacion, nombre, edad, salarioBase, horasTrabajadas, valorHora);
                listEmpleado.add(m3);
                break;
            }

            case 4: {
                System.out.print("""
                        Todos los Empleados. 
                        """);
                for (Empleado e : listEmpleado) {
                    System.out.println(e);
                }
                break;
            }

            case 5: {
                System.out.println("""
                        Mostrar Empleado por Tipo: 
                        1. Empleados Administrativos.
                        2. Empleados Ventas.
                        3. Empleados Horas.
                        """);
                System.out.print("Ingrese una opción: ");
                op = teclado.nextInt();
                switch (op) {
                    case 1: {
                        System.out.print("""
                        Empleados Administrativos. 
                        """);
                        for (Empleado e : listEmpleado) {
                            if (e instanceof EmpleadoAdministrativo) {
                                System.out.println(e);
                            }
                        }
                        break;
                    }
                    case 2: {
                        System.out.print("""
                        Empleados Ventas.
                        """);
                        for (Empleado e : listEmpleado) {
                            if (e instanceof EmpleadoVentas) {
                                System.out.println(e);
                            }
                        }
                        break;
                    }
                    case 3: {
                        System.out.print("""
                        Empleados Horas.
                        """);
                        for (Empleado e : listEmpleado) {
                            if (e instanceof EmpleadoHoras) {
                                System.out.println(e);
                            }
                        }
                        break;
                    }
                }
                break;
            }
            case 6: {
                System.out.print("""
                        Buscar Empleado. 
                        """);
                System.out.print("Ingrese la identificación a buscar: ");
                String idBuscar = teclado.next();

                boolean encontrado = false;

                for (Empleado e : listEmpleado) {
                    if (e.getIdentificacion().equals(idBuscar)) {
                        System.out.println("EMPLEADO ENCONTRADO.");
                        e.mostrarInformacion();
                        System.out.println("Salario Final: " + e.calcularSalarioF());
                        System.out.println("Salario con aumento: " + e.aumentarSalario());

                        if (e.validarMayor()) {
                            System.out.println("Es mayor de edad.");
                        } else {
                            System.out.println("Es menor de edad.");
                        }
                        encontrado = true;
                        break;
                    }
                }
                if (!encontrado) {
                    System.out.println("Error, Empleado no encontrado.");
                }
                break;
            }
            default:
                System.out.println("Opción no válida. Intente de nuevo.");
        }
    } while (op != 7);

    System.out.println("Programa finalizado.");

}