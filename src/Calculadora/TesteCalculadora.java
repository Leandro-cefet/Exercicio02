package Calculadora;

public class TesteCalculadora {

	public static void main(String[] args) {
		
		
        Calculadora calc = new Calculadora();

        double a = 10;
        double b = 5;

        
        double soma = calc.somar(a, b);
        double subtracao = calc.subtrair(a, b);
        double divisao = calc.dividir(a, b);
        double multiplicacao = calc.multiplicar(a, b);

        
        System.out.println("Soma: " + soma);
        System.out.println("Subtração: " + subtracao);
        System.out.println("Divisão: " + divisao);
        System.out.println("Multiplicação: " + multiplicacao);
		

	}

}