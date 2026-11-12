package carteira_digital;
public abstract class Cartao {

    private String nome;
    private double valor_armazenado;

    Cartao(String email, String senha) {
		super();
		// TODO Auto-generated constructor stub
	}

    public abstract void depositar(double valor);

    public abstract double sacar(double valor);

}
