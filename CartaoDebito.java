public class CartaoDebito extends Cartao{
	
    private String numero;
    private String dataValidade;
    private String cvv;

	public CartaoDebito(String email, String senha, double valor_armazenado) {
		super(email, senha, valor_armazenado);
		// TODO Auto-generated constructor stub
	}
	
    public void depositar(double valor) {
        if (valor > 0) {
            valor_armazenado += valor;
            System.out.println("Dep�sito realizado.");
        } else {
            System.out.println("Valor de dep�sito inv�lido.");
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
