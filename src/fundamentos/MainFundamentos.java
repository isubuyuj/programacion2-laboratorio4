package fundamentos;

import java.util.Locale;
import java.util.Scanner;

/**
 * Main que agrupa los ejercicios básicos de fundamentos (5 a 12).
 */
public class MainFundamentos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, "UTF-8");
        scanner.useLocale(Locale.US);

        System.out.println("=== Ejercicios de Fundamentos ===");

        ejercicio5ValidacionEdad(scanner);
        ejercicio6DivisionSegura(scanner);
        ejercicio7EntradaNumerica(scanner);
        ejercicio8PromedioNotas(scanner);
        ejercicio9NumeroMayor(scanner);
        ejercicio10EstadisticasBasicas(scanner);
        ejercicio11ClasificacionEdad(scanner);
        ejercicio12MenuBasico(scanner);

        scanner.close();
    }

    // =====================================================
    // EJERCICIO 5
    // Validación de Edad
    // =====================================================
    private static void ejercicio5ValidacionEdad(Scanner scanner) {
        System.out.println();
        System.out.println("--- Ejercicio 5: Validación de Edad ---");
        System.out.print("Ingrese su edad: ");

        try {
            int edad = Integer.parseInt(scanner.nextLine().trim());
            if (edad <= 0) {
                System.out.println("Error: la edad debe ser un número positivo.");
            } else {
                System.out.println("Edad válida: " + edad);
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: debe ingresar un número entero válido para la edad.");
        }
    }

    // =====================================================
    // EJERCICIO 6
    // División Segura
    // =====================================================
    private static void ejercicio6DivisionSegura(Scanner scanner) {
        System.out.println();
        System.out.println("--- Ejercicio 6: División Segura ---");
        try {
            System.out.print("Ingrese el primer número: ");
            double numerador = Double.parseDouble(scanner.nextLine().trim());
            System.out.print("Ingrese el segundo número: ");
            double denominador = Double.parseDouble(scanner.nextLine().trim());

            if (denominador == 0) {
                System.out.println("Error: no es posible dividir entre 0.");
            } else {
                double resultado = numerador / denominador;
                System.out.println("Resultado: " + resultado);
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: debe ingresar números válidos para la división.");
        }
    }

    // =====================================================
    // EJERCICIO 7
    // Entrada Numérica
    // =====================================================
    private static void ejercicio7EntradaNumerica(Scanner scanner) {
        System.out.println();
        System.out.println("--- Ejercicio 7: Entrada Numérica ---");
        System.out.print("Ingrese un número: ");

        try {
            double valor = Double.parseDouble(scanner.nextLine().trim());
            System.out.println("Número ingresado: " + valor);
        } catch (NumberFormatException e) {
            System.out.println("Error: se ha ingresado texto en lugar de un número.");
        }
    }

    // =====================================================
    // EJERCICIO 8
    // Promedio de Notas
    // =====================================================
    private static void ejercicio8PromedioNotas(Scanner scanner) {
        System.out.println();
        System.out.println("--- Ejercicio 8: Promedio de Notas ---");
        double[] notas = new double[5];
        double suma = 0;

        for (int i = 0; i < notas.length; i++) {
            System.out.print("Ingrese la nota " + (i + 1) + ": ");
            try {
                notas[i] = Double.parseDouble(scanner.nextLine().trim());
                suma += notas[i];
            } catch (NumberFormatException e) {
                System.out.println("Error: valor inválido. Se asigna 0 a esta nota.");
                notas[i] = 0;
                suma += 0;
            }
        }

        double promedio = suma / notas.length;
        System.out.println("Promedio de notas: " + promedio);
    }

    // =====================================================
    // EJERCICIO 9
    // Número Mayor
    // =====================================================
    private static void ejercicio9NumeroMayor(Scanner scanner) {
        System.out.println();
        System.out.println("--- Ejercicio 9: Número Mayor ---");
        try {
            System.out.print("Ingrese el primer número: ");
            double num1 = Double.parseDouble(scanner.nextLine().trim());
            System.out.print("Ingrese el segundo número: ");
            double num2 = Double.parseDouble(scanner.nextLine().trim());
            System.out.print("Ingrese el tercer número: ");
            double num3 = Double.parseDouble(scanner.nextLine().trim());

            double mayor = num1;
            if (num2 > mayor) {
                mayor = num2;
            }
            if (num3 > mayor) {
                mayor = num3;
            }

            System.out.println("El número mayor es: " + mayor);
        } catch (NumberFormatException e) {
            System.out.println("Error: debe ingresar números válidos.");
        }
    }

    // =====================================================
    // EJERCICIO 10
    // Estadísticas Básicas
    // =====================================================
    private static void ejercicio10EstadisticasBasicas(Scanner scanner) {
        System.out.println();
        System.out.println("--- Ejercicio 10: Estadísticas Básicas ---");
        double[] numeros = new double[5];
        double suma = 0;

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Ingrese el número " + (i + 1) + ": ");
            try {
                numeros[i] = Double.parseDouble(scanner.nextLine().trim());
                suma += numeros[i];
            } catch (NumberFormatException e) {
                System.out.println("Error: valor inválido. Se asigna 0.");
                numeros[i] = 0;
            }
        }

        double promedio = suma / numeros.length;
        double mayor = numeros[0];
        double menor = numeros[0];

        for (double numero : numeros) {
            if (numero > mayor) {
                mayor = numero;
            }
            if (numero < menor) {
                menor = numero;
            }
        }

        System.out.println("Suma: " + suma);
        System.out.println("Promedio: " + promedio);
        System.out.println("Mayor: " + mayor);
        System.out.println("Menor: " + menor);
    }

    // =====================================================
    // EJERCICIO 11
    // Clasificación de Edad
    // =====================================================
    private static void ejercicio11ClasificacionEdad(Scanner scanner) {
        System.out.println();
        System.out.println("--- Ejercicio 11: Clasificación de Edad ---");
        System.out.print("Ingrese su edad: ");

        try {
            int edad = Integer.parseInt(scanner.nextLine().trim());
            if (edad < 0) {
                System.out.println("Error: la edad no puede ser negativa.");
            } else if (edad <= 12) {
                System.out.println("Clasificación: Niño");
            } else if (edad <= 17) {
                System.out.println("Clasificación: Adolescente");
            } else {
                System.out.println("Clasificación: Adulto");
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: debe ingresar un número entero para la edad.");
        }
    }

    // =====================================================
    // EJERCICIO 12
    // Menú Básico
    // =====================================================
    private static void ejercicio12MenuBasico(Scanner scanner) {
        System.out.println();
        System.out.println("--- Ejercicio 12: Menú Básico ---");
        System.out.println("1. Sumar");
        System.out.println("2. Restar");
        System.out.print("Seleccione una opción: ");

        try {
            int opcion = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Ingrese el primer número: ");
            double numero1 = Double.parseDouble(scanner.nextLine().trim());
            System.out.print("Ingrese el segundo número: ");
            double numero2 = Double.parseDouble(scanner.nextLine().trim());

            if (opcion == 1) {
                System.out.println("Resultado: " + (numero1 + numero2));
            } else if (opcion == 2) {
                System.out.println("Resultado: " + (numero1 - numero2));
            } else {
                System.out.println("Opción inválida. Debe ser 1 o 2.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: debe ingresar números válidos.");
        }
    }
}
