/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

/**
 *
 * @author Frappo
 */
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;
        do {
            System.out.println("\n===== EJERCICIOS =====");
            System.out.println("1. Verificación de Año Bisiesto");
            System.out.println("2. Mayor de Tres Números");
            System.out.println("3. Clasificación de Edad");
            System.out.println("4. Calculadora de Descuento por Categoría");
            System.out.println("5. Suma de Números Pares (while)");
            System.out.println("6. Contador Positivos/Negativos/Ceros (for)");
            System.out.println("7. Validación de Nota (do-while)");
            System.out.println("8. Precio Final con impuesto y descuento");
            System.out.println("9. Costo de Envío y Total de Compra");
            System.out.println("10. Actualización de Stock");
            System.out.println("11. Descuento Especial (variable global)");
            System.out.println("12. Array de Precios (modificación)");
            System.out.println("13. Array Recursivo (impresión)");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1: bisiesto(); break;
                case 2: mayorDeTres(); break;
                case 3: clasificacionEdad(); break;
                case 4: descuentoCategoria(); break;
                case 5: sumaPares(); break;
                case 6: contadorNumeros(); break;
                case 7: validacionNota(); break;
                case 8: precioFinal(); break;
                case 9: envioCompra(); break;
                case 10: actualizarStock(); break;
                case 11: descuentoEspecial(); break;
                case 12: arrayPrecios(); break;
                case 13: arrayRecursivo(); break;
                case 0: System.out.println("Saliendo..."); break;
                default: System.out.println("Opción inválida.");
            }
        } while (opcion != 0);

        sc.close();
    }

    //Ejercicios

    public static void bisiesto() {
        System.out.print("Ingrese un año: ");
        int anio = sc.nextInt();
        if ((anio % 4 == 0 && anio % 100 != 0) || (anio % 400 == 0))
            System.out.println("El año " + anio + " es bisiesto.");
        else
            System.out.println("El año " + anio + " no es bisiesto.");
    }

    public static void mayorDeTres() {
        System.out.print("Ingrese el primer número: ");
        int n1 = sc.nextInt();
        System.out.print("Ingrese el segundo número: ");
        int n2 = sc.nextInt();
        System.out.print("Ingrese el tercer número: ");
        int n3 = sc.nextInt();
        int mayor = Math.max(n1, Math.max(n2, n3));
        System.out.println("El mayor es: " + mayor);
    }

    public static void clasificacionEdad() {
        System.out.print("Ingrese su edad: ");
        int edad = sc.nextInt();
        if (edad < 12) System.out.println("Eres un Niño.");
        else if (edad <= 17) System.out.println("Eres un Adolescente.");
        else if (edad <= 59) System.out.println("Eres un Adulto.");
        else System.out.println("Eres un Adulto mayor.");
    }

    public static void descuentoCategoria() {
        System.out.print("Ingrese el precio: ");
        double precio = sc.nextDouble();
        System.out.print("Ingrese categoría (A/B/C): ");
        char cat = sc.next().toUpperCase().charAt(0);
        double desc = 0;
        switch (cat) {
            case 'A': desc = 0.10; break;
            case 'B': desc = 0.15; break;
            case 'C': desc = 0.20; break;
            default: System.out.println("Categoría inválida."); return;
        }
        double finalP = precio - (precio * desc);
        System.out.println("Descuento aplicado: " + (desc * 100) + "%");
        System.out.println("Precio final: " + finalP);
    }

    public static void sumaPares() {
        int suma = 0, num;
        do {
            System.out.print("Ingrese un número (0 para terminar): ");
            num = sc.nextInt();
            if (num % 2 == 0) suma += num;
        } while (num != 0);
        System.out.println("La suma de los pares es: " + suma);
    }

    public static void contadorNumeros() {
        int pos = 0, neg = 0, ceros = 0;
        for (int i = 1; i <= 10; i++) {
            System.out.print("Ingrese el número " + i + ": ");
            int num = sc.nextInt();
            if (num > 0) pos++;
            else if (num < 0) neg++;
            else ceros++;
        }
        System.out.println("Positivos: " + pos);
        System.out.println("Negativos: " + neg);
        System.out.println("Ceros: " + ceros);
    }

    public static void validacionNota() {
        int nota;
        do {
            System.out.print("Ingrese una nota (0-10): ");
            nota = sc.nextInt();
            if (nota < 0 || nota > 10) {
                System.out.println("Error: Nota inválida.");
            }
        } while (nota < 0 || nota > 10);
        System.out.println("Nota guardada correctamente.");
    }

    public static void precioFinal() {
        System.out.print("Ingrese precio base: ");
        double base = sc.nextDouble();
        System.out.print("Ingrese impuesto %: ");
        double imp = sc.nextDouble() / 100;
        System.out.print("Ingrese descuento %: ");
        double desc = sc.nextDouble() / 100;
        double total = base + (base * imp) - (base * desc);
        System.out.println("El precio final es: " + total);
    }

    public static void envioCompra() {
        System.out.print("Ingrese precio producto: ");
        double precio = sc.nextDouble();
        System.out.print("Ingrese peso (kg): ");
        double peso = sc.nextDouble();
        System.out.print("Ingrese zona (Nacional/Internacional): ");
        String zona = sc.next();
        double costoEnvio = zona.equalsIgnoreCase("Nacional") ? peso * 5 : peso * 10;
        double total = precio + costoEnvio;
        System.out.println("Costo envío: " + costoEnvio);
        System.out.println("Total a pagar: " + total);
    }

    public static void actualizarStock() {
        System.out.print("Stock actual: ");
        int stock = sc.nextInt();
        System.out.print("Cantidad vendida: ");
        int vendida = sc.nextInt();
        System.out.print("Cantidad recibida: ");
        int recibida = sc.nextInt();
        int nuevo = stock - vendida + recibida;
        System.out.println("Nuevo stock: " + nuevo);
    }

    static double DESCUENTO_GLOBAL = 0.10;
    public static void descuentoEspecial() {
        System.out.print("Ingrese precio: ");
        double precio = sc.nextDouble();
        double desc = precio * DESCUENTO_GLOBAL;
        double finalP = precio - desc;
        System.out.println("Descuento aplicado: " + desc);
        System.out.println("Precio final: " + finalP);
    }

    public static void arrayPrecios() {
        double[] precios = {199.99, 299.5, 149.75, 399.0, 89.99};
        System.out.println("Precios originales:");
        for (double p : precios) System.out.println("Precio: $" + p);
        precios[2] = 129.99;
        System.out.println("Precios modificados:");
        for (double p : precios) System.out.println("Precio: $" + p);
    }

    public static void arrayRecursivo() {
        double[] precios = {199.99, 299.5, 149.75, 399.0, 89.99};
        System.out.println("Precios originales:");
        imprimirArray(precios, 0);
        precios[2] = 129.99;
        System.out.println("Precios modificados:");
        imprimirArray(precios, 0);
    }

    public static void imprimirArray(double[] arr, int i) {
        if (i < arr.length) {
            System.out.println("Precio: $" + arr[i]);
            imprimirArray(arr, i + 1);
        }
    }
}

