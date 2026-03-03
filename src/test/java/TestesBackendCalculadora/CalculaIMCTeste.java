package TestesBackendCalculadora;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import FontesBackendCalculadora.CalculaIMC;

public class CalculaIMCTeste {

	double resultadoEsperado;
	double resultadoReal;
	
	@Test
	public void testeImcPeso63eAltura170cm() {
		resultadoEsperado = 21.8;
		double altura = Math.pow(1.70, 2);
		CalculaIMC calc = new CalculaIMC();
		resultadoReal = calc.calcularIMC(63, altura);
		System.out.println(resultadoReal);
		assertEquals(resultadoReal, resultadoEsperado, 0.1);
	}

}
