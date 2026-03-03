package FontesBackendCalculadora;

public class CalculadoraAritmetica {
	
	public double soma(double numero1, double numero2) {
		return numero1 + numero2;
	}
	
	public double subtracao(double numero1, double numero2) {
		return numero2 - numero1;
	}

	public double multiplicacao(double numero1, double numero2) {
		return numero1 * numero2;
	}
	
	public Double divisao(double numero1, double numero2) {
		if(numero2 == 0) {
			return null;
		}else {
			return numero2/numero1;
		}
	}
}
