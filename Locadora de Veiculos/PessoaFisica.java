public class PessoaFisica extends Cliente {

	private String cpf;
	private boolean emprestimoAtivo;

	public PessoaFisica(String nome, String telefone, String endereco, String cpf) {
		super(nome, telefone, endereco);
		this.cpf = cpf;
		emprestimoAtivo = false;
	}

	@Override
	public boolean podeEmprestar() {
		if(emprestimoAtivo == true) {
			return false;
		}
		return true;
	}

	public String getCpf() {
		return cpf;
	}
	public boolean isEmprestimoAtivo() {
		return emprestimoAtivo;
	}
	public void setEmprestimoAtivo(boolean emprestimoAtivo) {
		this.emprestimoAtivo = emprestimoAtivo;
	}

	@Override
	public String toString() {
		return "[Pessoa Fisica] " + super.toString() + " cpf: " + cpf;
	}
}
