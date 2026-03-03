package FontesBackendCalculadora;

public class CalculaIMC {

	//Cálculo do índice de massa corporal
	public double calcularIMC(double peso, double quadradoDaAltura) {
		double resultado = 0;
		CalculadoraAritmetica calc = new CalculadoraAritmetica();
		resultado = calc.divisao(quadradoDaAltura, peso);
		return resultado;
	}
	
}
