public abstract class Cliente {

	private String nome;
	private String telefone;
	private String endereco;

	public Cliente(String nome, String telefone, String endereco) {
		this.nome = nome;
		this.telefone = telefone;
		this.endereco = endereco;
	}

	public abstract boolean podeEmprestar();

	public String getNome() {
		return nome;
	}
	public String getTelefone() {
		return telefone;
	}
	public String getEndereco() {
		return endereco;
	}

	@Override
	public String toString() {
		return nome + " tel: " + telefone + " end: " + endereco;
	}
}
