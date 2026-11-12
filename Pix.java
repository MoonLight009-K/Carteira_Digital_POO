package carteira_digital;

import java.util.Scanner;

public class Pix extends Tipo_Pagamento{
	protected String cpf;
	protected String telefone;
	protected String email;
	protected String chavePix;

	Pix(String email, String senha, String cpf, String telefone) {
		super(email, senha);
		this.cpf = cpf;
		this.telefone = telefone;
	}
	
}
