package carteira_digital;

import java.util.ArrayList;
import java.util.List;

public class Tipo_Pagamento extends Acesso_Conta {
	Tipo_Pagamento(String email, String senha) {
		super(email, senha);
		// TODO Auto-generated constructor stub
	}

	protected List<Pagamento> pagamentos = new ArrayList<>();
}
