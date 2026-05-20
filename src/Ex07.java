void main() {
    Scanner sc = new Scanner(System.in);

    IO.println("Digite uma letra pra descobrir se é uma vogal ou não");
    String letra = sc.next();

    switch (letra) {
        case "A":
            IO.println(letra + " É uma vogal");
            break;

        case "E":
            IO.println(letra + " É uma vogal");
            break;

        case "I":
            IO.println(letra + " É uma vogal");
            break;

        case "O":
            IO.println(letra + " É uma vogal");
            break;

        case "U":
            IO.println(letra + " É uma vogal");
            break;

        default:
            IO.println(letra + "é uma consoante");
    }
}