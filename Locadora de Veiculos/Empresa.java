public class Empresa extends Cliente {

	private String cnpj;
	private String representante;

	public Empresa(String nome, String telefone, String endereco, String cnpj, String representante) {
		super(nome, telefone, endereco);
		this.cnpj = cnpj;
		this.representante = representante;
	}

	@Override
	public boolean podeEmprestar() {
		return true;
	}

	public String getCnpj() {
		return cnpj;
	}
	public String getRepresentante() {
		return representante;
	}

	@Override
	public String toString() {
		return "[Empresa] " + super.toString() + " cnpj: " + cnpj + " representante: " + representante;
	}
}
