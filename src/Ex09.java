void main() {
    Scanner sc = new Scanner(System.in);

    IO.println("Digite uma letra referente ao conceito do aluno");
    String letra = sc.next();

    switch (letra) {
        case "A":
            IO.println(letra + " - Aluno em estado: Excelente");
            break;

        case "B":
            IO.println(letra + " - Aluno em estado: Bom");
            break;

        case "C":
            IO.println(letra + " - Aluno em estado: Regular");
            break;

        case "D":
            IO.println(letra + " - Aluno em estado: Ruim");
            break;

        default:
            IO.println("Letra invalida");
    }
}