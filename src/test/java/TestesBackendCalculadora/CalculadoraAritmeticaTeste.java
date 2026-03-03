package TestesBackendCalculadora;

import static org.junit.Assert.*;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import FontesBackendCalculadora.CalculadoraAritmetica;

public class CalculadoraAritmeticaTeste {

	//atributos para controle do resultado do teste
	double resultadoEsperado;
	double resultadoReal;
	
	
	private static int contadorTeste = 0;
	private String nomeTeste;
	
	//Preparação do teste
	@Before
	public void prepararTeste() {
		contadorTeste++;
		System.out.println("Iniciando o teste número: " + contadorTeste);
	}
	//Encerramento do teste
	@After
	public void encerrarTeste() {
		System.out.print(nomeTeste);
		System.out.print(" - resultado = ");
		System.out.println(resultadoReal);
	}
	
	
	@Test
	public void testeSomar6com2() {
		nomeTeste = "Teste de somar 6 com 2";
		resultadoEsperado = 8;
		CalculadoraAritmetica calc = new CalculadoraAritmetica();
		resultadoReal = calc.soma(6, 2);
		assertEquals(resultadoReal, resultadoEsperado, 0);
	}
	
	@Test
	public void testeSomar3com5() {
		nomeTeste = "Teste de somar 3 com 5";
		resultadoEsperado = 8;
		CalculadoraAritmetica calc = new CalculadoraAritmetica();
		resultadoReal = calc.soma(3, 5);
		assertEquals(resultadoReal, resultadoEsperado, 0);
	}
	
	@Test
	public void testeMultiplicar3com5() {
		nomeTeste = "Teste de multiplicar 3 com 5";
		resultadoEsperado = 15;
		CalculadoraAritmetica calc = new CalculadoraAritmetica();
		resultadoReal = calc.multiplicacao(3, 5);
		assertEquals(resultadoReal, resultadoEsperado, 0);
	}
	
	@Test
	public void testeSubtrair3de5() {
		nomeTeste = "Teste de subtrair 3 com 5";
		resultadoEsperado = 2;
		CalculadoraAritmetica calc = new CalculadoraAritmetica();
		resultadoReal = calc.subtracao(3, 5);
		assertEquals(resultadoReal, resultadoEsperado, 0);
	}
	
	@Test
	public void testeDividir25por5() {
		nomeTeste = "Teste de dividir 25 com 5";
		resultadoEsperado = 5;
		CalculadoraAritmetica calc = new CalculadoraAritmetica();
		resultadoReal = calc.divisao(5, 25);
		assertEquals(resultadoReal, resultadoEsperado, 0);
	}

	@Test
	public void testeDividir17por3() {
		nomeTeste = "Teste de dividir 17 com 3";
		resultadoEsperado = 5.666;
		CalculadoraAritmetica calc = new CalculadoraAritmetica();
		resultadoReal = calc.divisao(3, 17);
		assertEquals(resultadoReal, resultadoEsperado, 0.001);
	}
	
}
