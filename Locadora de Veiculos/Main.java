import java.util.Scanner;

public class Main {

	static Scanner sc = new Scanner(System.in);
	static Locadora locadora;

	public static void main(String[] args) {

		System.out.println("=== Sistema Locadora ===");
		System.out.print("Nome da locadora: ");
		String nome = sc.nextLine();
		System.out.print("Endereco: ");
		String end = sc.nextLine();
		System.out.print("Telefone: ");
		String tel = sc.nextLine();

		locadora = new Locadora(nome, end, tel);

		int op = -1;
		while(op != 0) {
			System.out.println("\n---- MENU ----");
			System.out.println("1 - Cadastrar veiculo");
			System.out.println("2 - Cadastrar cliente");
			System.out.println("3 - Realizar emprestimo");
			System.out.println("4 - Renovar emprestimo");
			System.out.println("5 - Finalizar emprestimo");
			System.out.println("6 - Listar carros");
			System.out.println("7 - Listar clientes");
			System.out.println("8 - Listar emprestimos ativos");
			System.out.println("0 - Sair");
			System.out.print("opcao: ");
			op = Integer.parseInt(sc.nextLine());

			if(op == 1) {
				cadastrarVeiculo();
			} else if(op == 2) {
				cadastrarCliente();
			} else if(op == 3) {
				realizarEmprestimo();
			} else if(op == 4) {
				renovarEmprestimo();
			} else if(op == 5) {
				finalizarEmprestimo();
			} else if(op == 6) {
				locadora.listarCarros();
			} else if(op == 7) {
				locadora.listarClientes();
			} else if(op == 8) {
				locadora.listarEmprestimosAtivos();
			} else if(op == 0) {
				System.out.println("saindo...");
			} else {
				System.out.println("opcao invalida");
			}
		}
	}

	static void cadastrarVeiculo() {
		System.out.println("\n-- Cadastrar Veiculo --");
		System.out.println("1 - Popular");
		System.out.println("2 - SUV");
		System.out.println("3 - Luxo");
		System.out.print("tipo: ");
		int tipo = Integer.parseInt(sc.nextLine());

		System.out.print("marca: ");
		String marca = sc.nextLine();
		System.out.print("modelo: ");
		String modelo = sc.nextLine();
		System.out.print("placa: ");
		String placa = sc.nextLine();
		System.out.print("ano: ");
		int ano = Integer.parseInt(sc.nextLine());
		System.out.print("valor locacao: ");
		double vloc = Double.parseDouble(sc.nextLine());
		System.out.print("valor multa: ");
		double vmulta = Double.parseDouble(sc.nextLine());

		if(tipo == 1) {
			System.out.print("tem ar condicionado? (s/n): ");
			boolean ar = sc.nextLine().equals("s");
			locadora.cadastrarCarro(new Popular(marca, modelo, placa, ano, vloc, vmulta, ar));

		} else if(tipo == 2) {
			System.out.print("tamanho porta malas: ");
			double pm = Double.parseDouble(sc.nextLine());
			System.out.print("tracao: ");
			String trac = sc.nextLine();
			System.out.print("combustivel: ");
			String comb = sc.nextLine();
			locadora.cadastrarCarro(new SUV(marca, modelo, placa, ano, vloc, vmulta, pm, trac, comb));

		} else if(tipo == 3) {
			System.out.print("quantidade airbags: ");
			int air = Integer.parseInt(sc.nextLine());
			System.out.print("tamanho porta malas: ");
			double pm = Double.parseDouble(sc.nextLine());
			System.out.print("tem gps? (s/n): ");
			boolean gps = sc.nextLine().equals("s");
			locadora.cadastrarCarro(new Luxo(marca, modelo, placa, ano, vloc, vmulta, air, pm, gps));

		} else {
			System.out.println("tipo invalido");
		}
	}

	static void cadastrarCliente() {
		System.out.println("\n-- Cadastrar Cliente --");
		System.out.println("1 - Pessoa Fisica");
		System.out.println("2 - Empresa");
		System.out.print("tipo: ");
		int tipo = Integer.parseInt(sc.nextLine());

		System.out.print("nome: ");
		String nome = sc.nextLine();
		System.out.print("telefone: ");
		String tel = sc.nextLine();
		System.out.print("endereco: ");
		String end = sc.nextLine();

		if(tipo == 1) {
			System.out.print("cpf: ");
			String cpf = sc.nextLine();
			locadora.cadastrarCliente(new PessoaFisica(nome, tel, end, cpf));

		} else if(tipo == 2) {
			System.out.print("cnpj: ");
			String cnpj = sc.nextLine();
			System.out.print("representante: ");
			String rep = sc.nextLine();
			locadora.cadastrarCliente(new Empresa(nome, tel, end, cnpj, rep));

		} else {
			System.out.println("tipo invalido");
		}
	}

	static void realizarEmprestimo() {
		System.out.println("\n-- Realizar Emprestimo --");
		locadora.listarCarros();
		locadora.listarClientes();

		System.out.print("numero do carro: ");
		int ic = Integer.parseInt(sc.nextLine());
		System.out.print("numero do cliente: ");
		int icl = Integer.parseInt(sc.nextLine());

		locadora.realizarEmprestimo(ic, icl);
	}

	static void renovarEmprestimo() {
		System.out.println("\n-- Renovar Emprestimo --");
		locadora.listarEmprestimosAtivos();
		System.out.print("numero do emprestimo: ");
		double i = Double.parseDouble(sc.nextLine());
		locadora.getEmprestimo(i).renovar();
	}

	static void finalizarEmprestimo() {
		System.out.println("\n-- Finalizar Emprestimo --");
		locadora.listarEmprestimosAtivos();
		System.out.print("numero do emprestimo: ");
		int i = Integer.parseInt(sc.nextLine());
		locadora.getEmprestimo(i).finalizar();
	}
}
