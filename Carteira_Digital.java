package carteira_digital;

public class Carteira_Digital {
	protected String email;
	protected String cpf;
	protected String telefone;
	protected String senha;
	protected double quant = 0;
	
	Carteira_Digital(String email, String cpf, String telefone){
		this.email = email;
		this.cpf = cpf;
		this.telefone = telefone;
	}
}
