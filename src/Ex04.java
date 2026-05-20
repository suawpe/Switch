void main() {
    Scanner sc = new Scanner(System.in);

    int escolha;

    IO.println("Qual valor do mês que voce quer verificar");

    escolha = sc.nextInt();

    switch (escolha) {
        case 1:
            IO.println("Mês +" + escolha + " é Janeiro");
            break;

        case 2:
            IO.println("Mês +" + escolha + " é Fevereiro");
            break;

        case 3:
            IO.println("Mês +" + escolha + " é Março");
            break;

        case 4:
            IO.println("Mês +" + escolha + " é Abril");
            break;

        case 5:
            IO.println("Mês +" + escolha + " é Maio");
            break;

        case 6:
            IO.println("Mês +" + escolha + " é Junho");
            break;

        case 7:
            IO.println("Mês +" + escolha + " é Julho");
            break;

        case 8:
            IO.println("Mês +" + escolha + " é Agosto");
            break;

        case 9:
            IO.println("Mês +" + escolha + " é Setembro");
            break;

        case 10:
            IO.println("Mês +" + escolha + " é Outubro");
            break;

        case 11:
            IO.println("Mês +" + escolha + " é Novembro");
            break;

        case 12:
            IO.println("Mês +" + escolha + " é Dezembro");
            break;

        default:
            IO.println("Opção Invalida");
    }
}