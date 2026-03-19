/*
 * Program.java                    7/10/2025
 * 
 * Programa "Donat un nombre enter positiu, determina si és parell. No emprar els operadors divisió entera ni mòdul. El nombre zero es considera parell." en Java
 * 
 * Copyright 2025  Max Briam Aguirre Loza <a250979ma@escoladeltreball.org>
 * 
 * This is free software, licensed under the GNU General Public License v3.
 * See http://www.gnu.org/licenses/gpl.html for more information.
 * 
 */
public class Program {
	/**
	 * Determina si un número entero positivo es par sin usar división ni módulo.
	 *
	 * @param numero el número entero positivo a verificar
	 * @return true si el número es par, false si es impar
	 */
	public boolean isEven(int numero) {
		boolean par;
		par = true;
		
		for (int i = 1; i <= numero; i++) {
			par = !par;
		}
		
		return par;
	}
	
	public static void main(String[] args) {
		int numero;
		boolean resultado;
		Program p = new Program();
		
		numero = 8;
		resultado = p.isEven(numero);
		
		if (resultado) {
			System.out.println(numero + " es par");
		} else {
			System.out.println(numero + " es impar");
		}
	}
}
