package repaso;

import java.util.Scanner;

public class eje2_8 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int[] numeros = { 2, 23, 43, 12, 6, 77, 80, 111, 56, 5, 80, 235, 55, 69, 9, 0, 71, 24, 124, 88, 67 };

		int opcion;

		do {
			System.out.println("\n----- MENU -----");
			System.out.println("1. Sumar todos los elementos");
			System.out.println("2. Sumar los numeros impares");
			System.out.println("3. Sumar los numeros pares");
			System.out.println("4. Media de todos los numeros");
			System.out.println("5. Media de los numeros impares");
			System.out.println("6. Media de los numeros pares");
			System.out.println("7. Mostrar numeros entre 45 y 60");
			System.out.println("8. Producto de los ultimos 10 numeros");
			System.out.println("9. Producto de los numeros de la posicion 10 a la 20");
			System.out.println("0. SALIR");
			System.out.print("Elige una opcion: ");
			opcion = sc.nextInt();

			switch (opcion) {
			case 1:
				int sumaTotal = 0;
				for (int n : numeros)
					sumaTotal += n;
				System.out.println("Suma de todos los elementos: " + sumaTotal);
				break;

			case 2:
				int sumaImpares = 0;
				for (int n : numeros)
					if (n % 2 != 0)
						sumaImpares += n;
				System.out.println("Suma de números impares: " + sumaImpares);
				break;

			case 3:
				int sumaPares = 0;
				for (int n : numeros)
					if (n % 2 == 0)
						sumaPares += n;
				System.out.println("Suma de números pares: " + sumaPares);
				
				break;

			case 4:
				int suma = 0;
				for (int n : numeros)
					suma += n;
				double media = (double) suma / numeros.length;
				System.out.println("Media de todos los numeros: " + media);
				break;

			case 5:
				int sumaImp = 0;
				int contadorImp = 0;
				for (int n : numeros) {
					if (n % 2 != 0) {
						sumaImp += n;
						contadorImp++;
					}
				}
				double mediaImp = contadorImp == 0 ? 0 : (double) sumaImp / contadorImp;
				System.out.println("Media de numeros impares: " + mediaImp);
				break;

			case 6:
				int sumaPa = 0;
				int contadorPa = 0;
				for (int n : numeros) {
					if (n % 2 == 0) {
						sumaPa += n;
						contadorPa++;
					}
				}
				double mediaPa = contadorPa == 0 ? 0 : (double) sumaPa / contadorPa;
				System.out.println("Media de numeros pares: " + mediaPa);
				break;

			case 7:
				System.out.print("Numeros entre 45 y 60: ");
				for (int n : numeros) {
					if (n >= 45 && n <= 60)
						System.out.print(n + " ");
				}
				System.out.println();
				break;

			case 8:
				long productoUlt10 = 1;
				for (int i = numeros.length - 10; i < numeros.length; i++) {
					productoUlt10 *= numeros[i];
				}
				System.out.println("Producto de los ultimos 10 numeros: " + productoUlt10);
				break;

			case 9:
				long producto10a20 = 1;
				for (int i = 10; i <= 20; i++) {
					producto10a20 *= numeros[i];
				}
				System.out.println("Producto de la posición 10 a 20: " + producto10a20);
				break;

			case 0:
				System.out.println("Saliendo del programa...");
				break;

			default:
				System.out.println("Opción no válida");
			}

		} while (opcion != 0);

		sc.close();
	}

}
