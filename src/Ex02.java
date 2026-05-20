void main() {
    Scanner sc = new Scanner(System.in);

    IO.println("Digite o primeiro numero que voce deseja");

    int num1 = sc.nextInt();

    IO.println("Digite o segundo numero que voce deseja");

    int num2 = sc.nextInt();

    IO.println("Qual operação voce deseja realizar?\n 1- Soma\n 2- Subtracao\n 3- Multiplicacao\n 4- Divisao");

    int escolha = sc.nextInt();

    switch (escolha) {
        case 1:
            IO.println("Soma: " + num1 + "+" + num2 + ": " + (num1+num2));
            break;

        case 2:
            IO.println("Subtração: " + num1 + "-" + num2 + ": " + (num1-num2));
            break;

        case 3:
            IO.println("Multiplicacao: " + num1 + "x" + num2 + ": " + (num1*num2));
            break;

        case 4:
            IO.println("Divisao: " + + num1 + "/" + num2 + ": " + (num1/num2));
            break;

        default:
            IO.println("Opção invalida");
    }
}