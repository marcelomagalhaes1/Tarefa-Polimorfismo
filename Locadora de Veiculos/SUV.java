public class SUV extends Carro {

	private double portaMalas;
	private String tracao;
	private String combustivel;

	public SUV(String marca, String modelo, String placa, int ano, double valorLocacao, double valorMulta, double portaMalas, String tracao, String combustivel) {
		super(marca, modelo, placa, ano, valorLocacao, valorMulta);
		this.portaMalas = portaMalas;
		this.tracao = tracao;
		this.combustivel = combustivel;
	}

	@Override
	public double calcularTotal(int renovacoes) {
		int renSemCusto = 3;
		int renComMulta = renovacoes - renSemCusto;

		if(renComMulta < 0)
			renComMulta = 0;

		return getValorLocacao() + (renComMulta * getValorMulta());
	}

	public double getPortaMalas() {
		return portaMalas;
	}
	public String getTracao() {
		return tracao;
	}
	public String getCombustivel() {
		return combustivel;
	}

	@Override
	public String toString() {
		return "[SUV] " + super.toString() + " tracao: " + tracao + " combustivel: " + combustivel;
	}
}
