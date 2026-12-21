import java.util.Locale;
import java.util.Scanner;

public class CadastroPessoa {
    public static void main(String[] args) {
        Locale brasil = Locale.forLanguageTag("pt-BR");

        try (Scanner entrada = new Scanner(System.in)) {
            System.out.println("Boas-vindas ao cadastro de pessoas!");

            System.out.print("Nome completo: ");
            String nomeCompleto = entrada.nextLine();

            // O CPF é texto para preservar os zeros à esquerda e a pontuação.
            System.out.print("CPF: ");
            String cpf = entrada.nextLine();

            System.out.print("Idade em anos: ");
            int idade = Integer.parseInt(entrada.nextLine().trim());

            System.out.print("Peso em kg (ex. 68,5): ");
            double peso = Double.parseDouble(entrada.nextLine().trim().replace(',', '.'));

            System.out.print("Altura em metros (ex. 1,75): ");
            double altura = Double.parseDouble(entrada.nextLine().trim().replace(',', '.'));

            System.out.print("Estado civil: ");
            String estadoCivil = entrada.nextLine();

            System.out.println("\nDados do cadastro");
            System.out.println("Nome completo: " + nomeCompleto);
            System.out.println("CPF: " + cpf);
            System.out.println("Idade: " + idade + " anos");
            System.out.printf(brasil, "Peso: %.2f kg%n", peso);
            System.out.printf(brasil, "Altura: %.2f m%n", altura);
            System.out.println("Estado civil: " + estadoCivil);
        }
    }
}
