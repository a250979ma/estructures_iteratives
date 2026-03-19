/*
 * Program.java                    7/10/2025
 * 
 * Programa "Llegeix una seqüència de nombres no negatius acabada en zero i escrigui la mitjana aritmètica dels nombres entrats. La mitjana aritmètica d'una seqüència numèrica es calcula sumant els elements de la seqüència i dividint pel nombre d'elements " en Java
 * 
 * Copyright 2025  Max Briam Aguirre Loza <a250979ma@escoladeltreball.org>
 * 
 * This is free software, licensed under the GNU General Public License v3.
 * See http://www.gnu.org/licenses/gpl.html for more information.'k.
 * 
 */
import java.util.Scanner;

public class ProgramTUI {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		int suma, contador, numero;
		suma = 0;
		contador = 0;
		System.out.print("Introduce una secuencia de números no negativos (acabada en 0):\n");
		numero = s.nextInt();
		while (numero != 0) {
			suma = suma + numero;
			contador = contador + 1;
			numero = s.nextInt();
		}
		if (contador > 0) {
			double media = suma / contador;
			System.out.print("La media aritmética es: " + media);
		} else {
			System.out.print("No se introdujeron números");
		}
	}
}
