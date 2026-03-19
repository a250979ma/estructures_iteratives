/*
 * Program.java                    7/10/2025
 * 
 * Programa "Donats el capital inicial, el % d'interès i el nombre d’anys de durada d’una inversió bancària capitalitzada segons interès compost, calcula el capital obtingut al finalitzar l'últim any. El capital acumulat des de l'inici d'un any i l'inici de l'any següent es determina per la fórmula: C2 = C1 + C1 * interes / 100
" en Java
 * 
 * Copyright 2025  Max Briam Aguirre Loza <a250979ma@escoladeltreball.org>
 * 
 * This is free software, licensed under the GNU General Public License v3.
 * See http://www.gnu.org/licenses/gpl.html for more information.
 * 
 */
public class Program {
	/**
	 * Calcula el capital final de una inversión bancaria con interés compuesto.
	 *
	 * @param capitalInicial el capital inicial de la inversión
	 * @param interes el porcentaje de interés anual
	 * @param años el número de años de duración de la inversión
	 * @return el capital obtenido al finalizar el último año
	 */
	public double calculateFinalCapital(double capitalInicial, double interes, int años) {
		double capitalFinal;
		int i;
		capitalFinal = capitalInicial;
		
		for (i = 1; i <= años; i++) {
			capitalFinal = capitalFinal + capitalFinal * interes / 100;
		}
		return capitalFinal;
	}
	
	public static void main(String[] args) {
		double capitalInicial, interes, resultado;
		int años;
		Program p = new Program();
		
		capitalInicial = 1000;
		interes = 5;
		años = 3;
		
		resultado = p.calculateFinalCapital(capitalInicial, interes, años);
		System.out.printf("Capital final después de %d años: %.2f€\n", años, resultado);
	}
}
