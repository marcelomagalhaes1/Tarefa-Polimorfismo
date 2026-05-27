public class Emprestimo {

	private Carro carro;
	private Cliente cliente;
	private int renovacoes;
	private boolean ativo;

	public Emprestimo(Carro carro, Cliente cliente) {
		this.carro = carro;
		this.cliente = cliente;
		this.renovacoes = 0;
		this.ativo = true;
	}

	public void renovar() {
		renovacoes = renovacoes + 1;
		System.out.println("Emprestimo renovado, total de renovacoes: " + renovacoes);
	}

	public double finalizar() {
		ativo = false;
		carro.setDisponivel(true);

		if(cliente instanceof PessoaFisica) {
			PessoaFisica pf = (PessoaFisica) cliente;
			pf.setEmprestimoAtivo(false);
		}

		double total = carro.calcularTotal(renovacoes);
		System.out.println("Emprestimo finalizado");
		System.out.println("Numero de renovacoes: " + renovacoes);
		System.out.printf("Valor total: R$ %.2f\n", total);
		return total;
	}

	public Carro getCarro() {
		return carro;
	}
	public Cliente getCliente() {
		return cliente;
	}
	public int getRenovacoes() {
		return renovacoes;
	}
	public boolean isAtivo() {
		return ativo;
	}

	@Override
	public String toString() {
		return "carro: " + carro.getModelo() + " cliente: " + cliente.getNome() + " renovacoes: " + renovacoes + " ativo: " + ativo;
	}
}
