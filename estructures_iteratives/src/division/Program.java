/*
 * Program.java                    7/10/2025
 * 
 * Programa "Donats el dividend, un nombre enter positiu i el divisor, un nombre enter positiu, calcula el quocient i el residu de la divisió entera i retorna la cadena
“quocient:residu”. No emprar els operadors divisió entera ni mòdul." en Java
 * 
 * Copyright 2025  Max Briam Aguirre Loza <a250979ma@escoladeltreball.org>
 * 
 * This is free software, licensed under the GNU General Public License v3.
 * See http://www.gnu.org/licenses/gpl.html for more information.
 * 
 */
public class Program {
	/**
	 * Calcula el cociente y el residuo de una división entera sin usar división ni módulo.
	 *
	 * @param dividend el número entero positivo dividendo
	 * @param divisor el número entero positivo divisor
	 * @return cadena con el formato "cociente:residuo"
	 */
	public String divide(int dividend, int divisor) {
		int quocient, residu;
		quocient = 0;
		residu = dividend;
		while (residu >= divisor) {
			residu = residu - divisor;
			quocient = quocient + 1;
		}
		return quocient + ":" + residu;
	}
	
	public static void main(String[] args) {
		int dividend, divisor;
		String resultado;
		Program p = new Program();
		
		dividend = 17;
		divisor = 5;
		resultado = p.divide(dividend, divisor);
		
		System.out.println("Resultado: " + resultado);
	}
}
