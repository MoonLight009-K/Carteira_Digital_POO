package carteira_digital;

public class CartaoCredito extends Cartao {
    private double limiteTotal;
    private double limiteDisponivel;
    private String numero;
    private String dataValidade;
    private String cvv;

	CartaoCredito(String email, String senha, double valor_armazenado) {
		super(email, senha, valor_armazenado);
		// TODO Auto-generated constructor stub
	}
	
    public void depositar(double valor) {
        if (valor > 0) {
            limiteDisponivel += valor;
            System.out.println("Dep�sito realizado.");
        } else {
            System.out.println("Valor de dep�sito inv�lido.");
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
