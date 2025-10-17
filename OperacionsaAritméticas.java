import java.util.Scanner;

public class OperacionsaAritméticas {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String nombre = "";
        int edad = 0;
        double altura = 0;
        double peso = 0;

        boolean sortir = false;

        while (!sortir) {
            System.out.println("\n===== MENÚ PRINCIPAL =====");
            System.out.println("a) Introducir datos");
            System.out.println("b) Modificar datos");
            System.out.println("c) Visualizar datos");
            System.out.println("d) Salir");
            System.out.print("Opción: ");
            String opcion = sc.nextLine().trim().toLowerCase();

            switch (opcion) {
                case "a":
                    try {
                        System.out.print("Introduce tu nombre: ");
                        nombre = sc.nextLine().trim();
                        if (nombre.isEmpty()) {
                            throw new IllegalArgumentException("Error: El nombre no puede quedar vacío.");
                        }

                        System.out.print("Introduce tu edad: ");
                        edad = Integer.parseInt(sc.nextLine());
                        if (edad <= 0 || edad > 120) {
                            throw new IllegalArgumentException("Error: La edad debe ser un entero positivo ≤ 120.");
                        }

                        System.out.print("Introduce tu altura (en metros): ");
                        altura = Double.parseDouble(sc.nextLine().replace(',', '.'));
                        if (altura <= 0 || altura >= 2.5) {
                            throw new IllegalArgumentException("Error: La altura debe estar entre 0.5 y 2.5 metros.");
                        }

                        System.out.print("Introduce tu peso (en kg): ");
                        peso = Double.parseDouble(sc.nextLine().replace(',', '.'));
                        if (peso <= 0 || peso > 250) {
                            throw new IllegalArgumentException("Error: El peso debe ser un valor positivo razonable.");
                        }

                        System.out.println("Datos introducidos correctamente.");
                    } catch (NumberFormatException e) {
                        System.out.println("Error: Formato númerico inválido.");
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case "b":
                    if (nombre.isEmpty()) {
                        System.out.println("No hay datos introducidos aún.");
                        break;
                    }

                    System.out.println("¿Qué dato deseas modificar?");
                    System.out.println("1) Nombre");
                    System.out.println("2) Edad");
                    System.out.println("3) Altura");
                    System.out.println("4) Peso");
                    System.out.print("Opción: ");
                    String op = sc.nextLine();

                    try {
                        switch (op) {
                            case "1":
                                System.out.print("Nuevo nombre: ");
                                String nuevoNombre = sc.nextLine().trim();
                                if (nuevoNombre.isEmpty()) {
                                    throw new IllegalArgumentException("Error: El nombre no puede quedar vacío.");
                                }
                                nombre = nuevoNombre;
                                break;
                            case "2":
                                System.out.print("Nueva edad: ");
                                int nuevaEdad = Integer.parseInt(sc.nextLine());
                                if (nuevaEdad <= 0 || nuevaEdad > 110) {
                                    throw new IllegalArgumentException("Error: La edad debe ser un entero positivo ≤ 120.");
                                }
                                edad = nuevaEdad;
                                break;
                            case "3":
                                System.out.print("Nueva altura (en metros): ");
                                double nuevaAltura = Double.parseDouble(sc.nextLine().replace(',', '.'));
                                if (nuevaAltura <= 0 || nuevaAltura >= 2.2) {
                                    throw new IllegalArgumentException("Error: Altura inválida.");
                                }
                                altura = nuevaAltura;
                                break;
                            case "4":
                                System.out.print("Nuevo peso (en kg): ");
                                double nuevoPeso = Double.parseDouble(sc.nextLine().replace(',', '.'));
                                if (nuevoPeso <= 0 || nuevoPeso > 250) {
                                    throw new IllegalArgumentException("Error: Peso inválido.");
                                }
                                peso = nuevoPeso;
                                break;
                            default:
                                System.out.println("Opción inválida.");
                                break;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Error: Formato númerico inválido.");
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case "c":
                    if (nombre.isEmpty()) {
                        System.out.println("No hay datos para mostrar.");
                    } else {
                        System.out.println("\n===== DATOS PERSONALES =====");
                        System.out.println("Nombre: " + nombre);
                        System.out.println("Edad: " + edad + " años");
                        System.out.println("Altura: " + altura + " m");
                        System.out.println("Peso: " + peso + " kg");
                    }
                    break;

                case "d":
                    sortir = true;
                    System.out.println("¡Hasta pronto!");
                    break;

                default:
                    System.out.println("Opción no reconocida.");
                    break;
            }
        }

        sc.close();
    }
}
