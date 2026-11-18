package carteira_digital;
public abstract class Cartao {

    protected String nome;
    protected double valor_armazenado;

    Cartao(String email, String senha, double valor_armazenado2) {
		super();
		// TODO Auto-generated constructor stub
	}

    public abstract void depositar(double valor);

    public abstract double sacar(double valor);

}
