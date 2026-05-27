public class Luxo extends Carro {

	private int airbags;
	private double portaMalas;
	private boolean gps;

	public Luxo(String marca, String modelo, String placa, int ano, double valorLocacao, double valorMulta, int airbags, double portaMalas, boolean gps) {
		super(marca, modelo, placa, ano, valorLocacao, valorMulta);
		this.airbags = airbags;
		this.portaMalas = portaMalas;
		this.gps = gps;
	}

	@Override
	public double calcularTotal(int renovacoes) {
		int renSemCusto = 5;
		int renComMulta = renovacoes - renSemCusto;

		if(renComMulta < 0)
			renComMulta = 0;

		return getValorLocacao() + (renComMulta * getValorMulta());
	}

	public int getAirbags() {
		return airbags;
	}
	public double getPortaMalas() {
		return portaMalas;
	}
	public boolean isGps() {
		return gps;
	}

	@Override
	public String toString() {
		return "[Luxo] " + super.toString() + " airbags: " + airbags + " gps: " + gps;
	}
}
