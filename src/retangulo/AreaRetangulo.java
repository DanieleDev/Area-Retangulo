package retangulo;

import java.util.Scanner;

public class AreaRetangulo {
	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		System.out.println("Qual a altura do retângulo? ");
		var altura = scan.nextDouble();
		System.out.println("E qual é a medida da base? ");
		var base = scan.nextDouble();
		
		double area =  base * altura;
		System.out.println("A área do retângulo é: " + area);
	}

}
