import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        int opcao = 0;
        do  {
            System.out.println("escolha uma opção!");
            System.out.println("1 - Verificação de numero positivo ou negativo!");
            System.out.println("2 - Verificação se os numeros são iguais ou ver o maior e o menor");
            System.out.println("3 - Ver tabuada do numero selecionado!");
            System.out.println("4 - Calcular fatorial do numero selecionado!");
            System.out.println("5 - Crie um login!");
            System.out.println("6 - Encerrar programa!");
            opcao = scanner.nextInt();

            switch (opcao) {

                case 1:
                    System.out.println();
                    System.out.println("Digite um numero");
                    int numero = scanner.nextInt();
                    if (numero >= 0) {
                        System.out.println("Numero digitado é positivo!");
                    } else {
                        System.out.println("Numero digitado é negativo!");
                    }
                    System.out.println();
                    System.out.println("Pressione enter para continuar!");
                    scanner.nextLine();
                    scanner.nextLine();
                    break;

                case 2 :
                    System.out.println();
                    System.out.println("Escolha seu primeiro numero!");
                    int primeiroNumero = scanner.nextInt();
                    System.out.println("Escolha seu segundo numero!");
                    int segundoNumero = scanner.nextInt();
                    if (primeiroNumero == segundoNumero){
                        System.out.println("Os numeros sao iguais!");
                    }else if (primeiroNumero > segundoNumero){
                        System.out.println("Primeiro numero é maior que o segundo numero escolhido!");
                    }else {
                        System.out.println("Segundo numero escolhido e mairo que o primeiro!");
                    }
                    System.out.println();
                    System.out.println("Pressione enter para continuar!");
                    scanner.nextLine();
                    scanner.nextLine();
                    break;

                case 3:
                    System.out.println();
                    char continuar;

                    do {
                        System.out.println("Qual numero voce deseja ver a tabuada?");
                        int numeroTabuada = scanner.nextInt();

                        for (int i = 1; i <= 10; i++) {
                            System.out.println(numeroTabuada + " x " + i + " = " + (numeroTabuada * i));
                        }
                        System.out.println("Deseja ver outra tabuada?");
                        System.out.println("1 - S");
                        System.out.println("2 - N");
                        continuar = scanner.next().toUpperCase().charAt(0);

                    }while (continuar == 'S');

                    System.out.println();
                    System.out.println("pressione enter para continuar");
                    scanner.nextLine();
                    scanner.nextLine();
                    break;

                case 4:
                    System.out.println();

                    scanner.nextLine(); // <<< importante

                    System.out.println("Qual fatorial você quer ver?");
                    int numeroEscolhido = scanner.nextInt();

                    int fatorial = 1;

                    for (int i = numeroEscolhido; i >= 1; i--) {
                        fatorial *= i;
                    }

                    System.out.println(numeroEscolhido + "! = " + fatorial);
                    System.out.println();
                    System.out.println("pressione enter para continuar");
                    scanner.nextLine();
                    scanner.nextLine();
                    break;

                case 5:
                    System.out.println();
                    scanner.nextLine();

                    System.out.println("Digite seu nome de acesso");
                    String nomeAcesso = scanner.nextLine();
                    System.out.println("Digite sua senha");
                    String senhaAcesso = scanner.nextLine();
                    System.out.println();

                    System.out.println("~~~~~entrar~~~~~");
                    System.out.println();

                    System.out.println("digite seu login");
                    String nomeDigitado = scanner.nextLine();
                    System.out.println("digite sua senha");
                    String senhaDigitada = scanner.nextLine();

                    if (!nomeAcesso.equals(nomeDigitado) || !senhaAcesso.equals(senhaDigitada)){
                        System.out.println("Login ou senha incorretos");
                    }else {
                        System.out.println("Acesso autorizado!");
                    }

                    System.out.println();
                    System.out.println("pressione enter para continuar");
                    scanner.nextLine();
                    scanner.nextLine();
                    break;

                case 6:
                    System.out.println("Programa encerrado");
                    break;

                default:
                    System.out.println("Opção inválida");
                    break;
            }
            System.out.println("\nPressione enter para continuar!");
            scanner.nextLine();
        }
        while (opcao != 6);
        scanner.close();
        }
}