public class Pagamento {

        private String nome;
        private double valor;

        public void forma_pagamento() {
            System.out.println("Forma de pagamento: " + nome);
        }

        public String realizar_pagamento() {
            if (valor <= 0) {
                return "Valor inválido para pagamento.";
            }

            return "Pagamento de R$ " + valor
                + " realizado com sucesso.";
        }
    }





