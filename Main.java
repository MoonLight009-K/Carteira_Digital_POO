

import java.util.Scanner;

public class Main {
	package carteira_digital;
}

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Digite seu e-mail: ");
        String email = input.nextLine();

        System.out.print("Digite seu CPF: ");
        String cpf = input.nextLine();

        System.out.print("Digite seu telefone: ");
        String telefone = input.nextLine();

        Carteira_Digital carteira1 = new Carteira_Digital(email, cpf, telefone);

        input.close();
    }
}
	
	
	
	public static void main (String)[] args) {
		
		
		
		 private String usuario;
		  
		 private String senha;

		    public Acesso_Conta(String usuario, String senha) {
		        this.usuario = usuario;
		        this.senha = senha;
		    }

		    public void pagamento(Scanner input) {

		     
		    System.out.println(MENU DE PAGAMENTO);
		    System.out.println("Como deseja realizar o pagamento?");
		    System.out.println("1 - PIX");
		    System.out.println("2 - Cartão de crédito");
		    System.out.println("3 - Cartão de débito");
		    System.out.println("4 - Boleto");

		    System.out.print("Escolha uma opção: ");
		    int opcao = input.nextInt();

		    switch (opcao) {

		        case 1:
		            System.out.println("PAGAMENTO VIA PIX");
		            System.out.println("Escolha o tipo de chave PIX:");
		            System.out.println("1 - E-mail");
		            System.out.println("2 - Número de telefone");
		            System.out.println("3 - CPF");

		            System.out.print("Escolha uma opção: ");
		            string tipoPix = input.nextInt();

		            input.nextLine();

		            switch (tipoPix) {

		            case 1:
		                System.out.print("Digite o e-mail: ");
		                chavePix = input.nextLine();
		                tipoChave = "E-mail";
		                break;

		            case 2:
		                System.out.print("Digite o número de telefone: ");
		                chavePix = input.nextLine();
		                tipoChave = "Telefone";
		                break;

		            case 3:
		                System.out.print("Digite o CPF: ");
		                chavePix = input.nextLine();
		                tipoChave = "CPF";
		                break;

		            default:
		                System.out.println("Opção inválida!");
		                return;
		        }

		        System.out.println("CONFIRMAÇÃO DA CARTEIRA DIGITAL");
		        System.out.println("Tipo de chave: " + tipoChave);
		        System.out.println("Chave informada: " + chavePix);

		        System.out.print("Essa carteira digital está correta? (S/N): ");
		        String confirmacao = input.nextLine();

		        if (confirmacao.equalsIgnoreCase("S")) {
		            System.out.println("Carteira digital confirmada!");
		            System.out.println("Prosseguindo com o pagamento...");
		        } else {
		            System.out.println("Pagamento cancelado. Verifique os dados da carteira.");
		        }

		        break;
 




		    }
}