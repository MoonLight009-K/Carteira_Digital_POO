package carteira_digital;

public class CartaoCredito extends Cartao {
    private double limiteTotal;
    private double limiteDisponivel;
    private String numero;
    private String dataValidade;

	CartaoCredito(String email, String senha) {
		super(email, senha);
		// TODO Auto-generated constructor stub
	}
	
    public void depositar(double valor) {
        if (valor > 0) {
            limiteDisponivel += valor;
            System.out.println("Depósito realizado.");
        } else {
            System.out.println("Valor de depósito inválido.");
        }
    }

    public double sacar(double valor) {
        if (valor > 0 && valor <= limiteDisponivel) {
            limiteDisponivel -= valor;
            return valor;
        }

        return 0.0;
    }

}
