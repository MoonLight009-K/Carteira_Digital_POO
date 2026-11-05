package javapyton;

public class Cartoes {

    private String nome;
    private double valor_armazenado;

    Cartoes(String email, String senha) {
		super(email, senha);
		// TODO Auto-generated constructor stub
	}

    public String adicionar_cartao(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            return "Nome do cartão inválido.";
        }

        this.nome = nome;
        return "Cartão adicionado com sucesso.";
    }

    public void depositar(double valor) {
        if (valor > 0) {
            valor_armazenado += valor;
            System.out.println("Depósito realizado.");
        } else {
            System.out.println("Valor de depósito inválido.");
        }
    }

    public double sacar(double valor) {
        if (valor > 0 && valor <= valor_armazenado) {
            valor_armazenado -= valor;
            return valor;
        }

        return 0.0;
    }
}






























