/*
 * Program.java                    30/10/2025
 * 
 * Programa "Escriu la seqüència ascendent dels codis i caràcters del codi ASCII estès" en Java
 * 
 * Copyright 2025  Max Briam Aguirre Loza <a250979ma@escoladeltreball.org>
 * 
 * This is free software, licensed under the GNU General Public License v3.
 * See http://www.gnu.org/licenses/gpl.html for more information.
 * 
 */

public class Program {
	/**
	 * Muestra por pantalla la secuencia ascendente de los códigos y caracteres 
	 * del código ASCII extendido (desde el código 32 hasta el 255).
	 * 
	 * El método recorre todos los códigos ASCII desde 32 hasta 255,
	 * mostrando para cada código el carácter correspondiente.
	 */
	public void writeASCII() {
		int i;
		char ascii;
		for (i = 32; i <= 255; i++) {
			ascii = (char) i;
			System.out.print("\nEl codigo " + i + " es : " + ascii);
		}
		//~ i = 32;
		//~ while ( i <= 255){
			//~ ascii = (char) i;
			//~ System.out.print("\nEl codigo " + i + " es : " + ascii);
			//~ i++;
		//~ }
	}
	public static void main(String[] args) {
		Program p = new Program();
		p.writeASCII();
	}
}
