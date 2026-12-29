import java.util.Scanner;

public class ValidadorDocumento {

    // Função para validar o CPF
    public static boolean validarCPF(String cpf) {
        cpf = cpf.replaceAll("[^0-9]", "");  // Remover caracteres não numéricos

        // Verificar se o CPF tem 11 caracteres
        if (cpf.length() != 11) {
            return false;  // Estado 1: CPF com tamanho incorreto
        }

        // Cálculo do primeiro dígito verificador (Estado 2)
        int[] pesos1 = {10, 9, 8, 7, 6, 5, 4, 3, 2};
        int soma1 = 0;
        for (int i = 0; i < 9; i++) {
            soma1 += Integer.parseInt(String.valueOf(cpf.charAt(i))) * pesos1[i];
        }
        int resto1 = soma1 % 11;
        int digito1 = (resto1 < 2) ? 0 : 11 - resto1;

        // Cálculo do segundo dígito verificador (Estado 3)
        int[] pesos2 = {11, 10, 9, 8, 7, 6, 5, 4, 3, 2};
        int soma2 = 0;
        for (int i = 0; i < 9; i++) {
            soma2 += Integer.parseInt(String.valueOf(cpf.charAt(i))) * pesos2[i];
        }
        soma2 += digito1 * 2;
        int resto2 = soma2 % 11;
        int digito2 = (resto2 < 2) ? 0 : 11 - resto2;

        // Verificação final se os dois dígitos verificadores estão corretos (Estado 4)
        return cpf.charAt(9) == (char) (digito1 + '0') && cpf.charAt(10) == (char) (digito2 + '0');
    }

    // Função para validar o RG
    public static boolean validarRG(String rg) {
        rg = rg.replaceAll("[^0-9]", "");  // Remover caracteres não numéricos

        // Verificar se o RG tem 9 ou 10 caracteres
        return rg.length() == 9 || rg.length() == 10;  // Estado 3
    }

    // Função principal para interação com o usuário
    public static void main(String[] args) {
        // Criar o scanner para ler entrada do usuário
        Scanner scanner = new Scanner(System.in);

        // Loop principal do programa
        while (true) {
            // Exibir o menu para o usuário
            System.out.println("\nEscolha uma opção:");
            System.out.println("1 - Validar CPF");
            System.out.println("2 - Validar RG");
            System.out.println("3 - Sair");
            System.out.print("Digite sua opção: ");
            
            int opcao = scanner.nextInt();
            scanner.nextLine();  // Consumir a linha em branco após o número

            if (opcao == 1) {
                // Validar CPF
                System.out.print("Digite o CPF para validação: ");
                String cpf = scanner.nextLine();
                if (validarCPF(cpf)) {
                    System.out.println("CPF válido!");
                } else {
                    System.out.println("CPF inválido.");
                }
            } else if (opcao == 2) {
                // Validar RG
                System.out.print("Digite o RG para validação: ");
                String rg = scanner.nextLine();
                if (validarRG(rg)) {
                    System.out.println("RG válido!");
                } else {
                    System.out.println("RG inválido.");
                }
            } else if (opcao == 3) {
                // Sair do programa
                System.out.println("Saindo do programa...");
                break;  // Encerra o loop e o programa
            } else {
                System.out.println("Opção inválida. Por favor, escolha 1 para CPF, 2 para RG ou 3 para sair.");
            }
        }

        // Fechar o scanner
        scanner.close();
    }
}
