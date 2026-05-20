void main() {
    Scanner sc = new Scanner(System.in);

    int codigo;

    IO.println("Bem-vindo a Lanchonete da Dona Neves\nQual o codigo do produto que voce deseja?");

    codigo = sc.nextInt();

    switch (codigo) {
        case 1:
            IO.println("X-Burguer\nValor: R$: 15\nCodigo: 1");
            break;
        case 2:
            IO.println("X-Salada\nValor: R$: 18\nCodigo: 2");
            break;

        case 3:
            IO.println("Refrigerante\nValor: R$: 7\nCodigo: 3");
            break;

        case 4:
            IO.println("Batata frita\nValor: R$: 12\nCodigo: 4");
            break;

        default:
            IO.println("Opção invalida");
    }
}