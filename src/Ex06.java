void main() {
    Scanner sc = new Scanner(System.in);

    IO.println("Bem vindo ao nosso portal de cursos!\n\nQual desses voce deseja \n\n 1 - Java\n 2 - Banco de Dados\n 3 - Desenvolvimento Web\n 4 - Redes");

    int escolha = sc.nextInt();

    switch (escolha) {
        case 1:
            IO.println("Curso de Java\n O curso de Java vai te ensinar como funciona a linguagem JAVA e suas diversas aplicações \n Duração: 6 Semestres");
            break;

        case 2:
            IO.println("Curso de Banco de Dados\n Oferece uma visão completa sobre banco de dados e com aplicações no dia a dia\n Duração: 5 Semestres");
            break;

        case 3:
            IO.println("Curso de Desenvolvimento Web\n Neste curso voce vai aprender o necessario para desenvolver um bom site\n Duração: 4 Semestres");
            break;

        case 4:
            IO.println("Curso de Redes\n Aqui voce ira aprender como a internet surgiu e como ela opera ate hoje\n Duração: 4 Semestres");
            break;

        default:
            IO.println("Opção invalida");
    }
}