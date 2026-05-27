public class Popular extends Carro {

	private boolean arCondicionado;

	public Popular(String marca, String modelo, String placa, int ano, double valorLocacao, double valorMulta, boolean arCondicionado) {
		super(marca, modelo, placa, ano, valorLocacao, valorMulta);
		this.arCondicionado = arCondicionado;
	}

	@Override
	public double calcularTotal(int renovacoes) {
		int renSemCusto = 1;
		int renComMulta = renovacoes - renSemCusto;

		if(renComMulta < 0)
			renComMulta = 0;

		return getValorLocacao() + (renComMulta * getValorMulta());
	}

	public boolean isArCondicionado() {
		return arCondicionado;
	}

	@Override
	public String toString() {
		return "[Popular] " + super.toString() + " ar condicionado: " + arCondicionado;
	}
}
