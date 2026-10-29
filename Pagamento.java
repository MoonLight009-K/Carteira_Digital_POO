package carteira_digital;

public class Pagamento extends Tipo_Pagamento implements forma_pagamento {
	Pagamento(String email, String senha) {
		super(email, senha);
		// TODO Auto-generated constructor stub
	}

	private String nome;
	private double valor;
	
	public void forma_pagamento() {
		
	}
	
	public String realizar_pagamento() {
		return "Pagamento realizado por " + this.nome + ".";
	}

	@Override
	public void preenchimento_dados() {
		// TODO Auto-generated method stub
		
	}
}
