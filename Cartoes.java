package carteira_digital;

public class Cartoes extends Tipo_Pagamento{
	Cartoes(String email, String senha) {
		super(email, senha);
		// TODO Auto-generated constructor stub
	}

	private String nome;
	private double valor_armazenado;
	
	public String adicionar_cartao() {
		return "";
	}
	
	public void depositar() {
		
	}
	
	public double sacar() {
		return 0;
	}
}
