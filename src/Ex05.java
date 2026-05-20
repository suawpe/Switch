void main() {
    Scanner sc = new Scanner(System.in);

    IO.println("Qual seu código de acesso?");

    String codigo = sc.next();

    switch (codigo) {
        case "A":
            IO.println("A - Administrador\nAcesso total liberado");
            break;

        case "F":
            IO.println("F - Funcionario\nAcesso Parcial");
            break;

        case "C":
            IO.println("C - Cliente\n Acesso Basico");
            break;

        default:
            IO.println("Opção Invalida");
    }
}