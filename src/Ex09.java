void main() {
    Scanner sc = new Scanner(System.in);

    IO.println("Bem-vindo ao Menu do sistema\n1 - Cadastrar usuário\n2 - Listar usuários\n3 - Atualizar usuário\n4 - Excluir usuário\n5 - Encerrar sistema");

    int escolha = sc.nextInt();

    switch (escolha) {
        case 1:
            IO.println("Você escolheu cadastrar usuário");
            break;

        case 2:
            IO.println("Voce escolheu listar usuarios");
            break;

        case 3:
            IO.println("Voce escolheu atualizar usuario");
            break;

        case 4:
            IO.println("Voce escolheu excluir usuario");
            break;

        case 5:
            IO.println("Voce escolheu sair");
            break;

        default:
            IO.println("Opcao invalida");
    }
}