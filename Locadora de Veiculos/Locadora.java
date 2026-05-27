import java.util.ArrayList;

public class Locadora {

	private String nome;
	private String endereco;
	private String telefone;
	private ArrayList<Carro> carros;
	private ArrayList<Cliente> clientes;
	private ArrayList<Emprestimo> emprestimos;

	public Locadora(String nome, String endereco, String telefone) {
		this.nome = nome;
		this.endereco = endereco;
		this.telefone = telefone;
		carros = new ArrayList<Carro>();
		clientes = new ArrayList<Cliente>();
		emprestimos = new ArrayList<Emprestimo>();
	}

	public void cadastrarCarro(Carro c) {
		carros.add(c);
		System.out.println("Carro adicionado: " + c);
	}

	public void cadastrarCliente(Cliente c) {
		clientes.add(c);
		System.out.println("Cliente adicionado: " + c);
	}

	public Emprestimo realizarEmprestimo(int indCarro, int indCliente) {
		Carro c = carros.get(indCarro);
		Cliente cl = clientes.get(indCliente);

		if(c.isDisponivel() == false) {
			System.out.println("Esse carro nao esta disponivel");
			return null;
		}

		if(cl.podeEmprestar() == false) {
			System.out.println("Esse cliente nao pode fazer emprestimo agora");
			return null;
		}

		c.setDisponivel(false);

		if(cl instanceof PessoaFisica) {
			PessoaFisica pf = (PessoaFisica) cl;
			pf.setEmprestimoAtivo(true);
		}

		Emprestimo emp = new Emprestimo(c, cl);
		emprestimos.add(emp);
		System.out.println("Emprestimo feito com sucesso!");
		return emp;
	}

	public void listarCarros() {
		System.out.println("\n-- lista de carros --");
		if(carros.size() == 0) {
			System.out.println("nenhum carro cadastrado");
			return;
		}
		for(int i = 0; i < carros.size(); i++) {
			String status = "disponivel";
			if(carros.get(i).isDisponivel() == false)
				status = "alugado";
			System.out.println(i + " - " + carros.get(i) + " [" + status + "]");
		}
	}

	public void listarClientes() {
		System.out.println("\n-- lista de clientes --");
		if(clientes.size() == 0) {
			System.out.println("nenhum cliente cadastrado");
			return;
		}
		for(int i = 0; i < clientes.size(); i++) {
			System.out.println(i + " - " + clientes.get(i));
		}
	}

	public void listarEmprestimosAtivos() {
		System.out.println("\n-- emprestimos ativos --");
		int cont = 0;
		for(int i = 0; i < emprestimos.size(); i++) {
			if(emprestimos.get(i).isAtivo()) {
				System.out.println(i + " - " + emprestimos.get(i));
				cont++;
			}
		}
		if(cont == 0)
			System.out.println("nenhum emprestimo ativo");
	}

	public Emprestimo getEmprestimo(int i) {
		return emprestimos.get(i);
	}

	public String getNome() {
		return nome;
	}
	public String getEndereco() {
		return endereco;
	}
	public String getTelefone() {
		return telefone;
	}
	public ArrayList<Carro> getCarros() {
		return carros;
	}
	public ArrayList<Cliente> getClientes() {
		return clientes;
	}
	public ArrayList<Emprestimo> getEmprestimos() {
		return emprestimos;
	}
}
