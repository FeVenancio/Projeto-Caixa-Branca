
public class TesteAutenticacao {

    public static void main(String[] args) {

        AutenticacaoRevisada autenticacao =
            new AutenticacaoRevisada();

        System.out.println("=== TESTES DE AUTENTICACAO ===");

        try {

            // Teste 1: Login correto
            boolean resultado1 =
                autenticacao.autenticar("teste", "123456");

            System.out.println(
                "Teste 1 - Login correto: "
                + (resultado1 ? "APROVADO" : "REPROVADO")
            );

            System.out.println(
                "Usuario: " + autenticacao.getUltimoUsuario()
            );

            // Teste 2: Senha incorreta
            boolean resultado2 =
                autenticacao.autenticar("teste", "000000");

            System.out.println(
                "Teste 2 - Senha incorreta: "
                + (!resultado2 ? "APROVADO" : "REPROVADO")
            );

            // Teste 3: Usuario inexistente
            boolean resultado3 =
                autenticacao.autenticar("inexistente", "123456");

            System.out.println(
                "Teste 3 - Usuario inexistente: "
                + (!resultado3 ? "APROVADO" : "REPROVADO")
            );

            // Teste 4: Campos vazios
            try {
                autenticacao.autenticar("", "");

                System.out.println(
                    "Teste 4 - Campos vazios: REPROVADO"
                );

            } catch (IllegalArgumentException e) {

                System.out.println(
                    "Teste 4 - Campos vazios: APROVADO"
                );
            }

            // Teste 5: Limpeza do ultimo usuario
            System.out.println(
                "Teste 5 - Limpeza do usuario: "
                + (autenticacao.getUltimoUsuario().isEmpty()
                    ? "APROVADO" : "REPROVADO")
            );

        } catch (Exception e) {
            System.out.println("Erro durante os testes:");
            e.printStackTrace();
        }
    }
}

