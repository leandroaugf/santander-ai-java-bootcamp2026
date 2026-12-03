
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class MainJSON {
    public static final List<String> TIPOS_ACEITOS =
            List.of("texto", "data", "data e hora", "inteiro", "flutuante", "booleano", "array");

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o valor de n: ");
        int n = sc.nextInt();
        sc.nextLine();

        System.out.println("FORMATO: NOME_CAMPO;VALOR;TIPO");
        System.out.println("Digite os valores separados por ';'");

        ArrayList<Campo> campos = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String in = sc.nextLine();
            String[] partes = in.split(";", -1);

            if (partes.length != 3) {
                System.out.println("Entrada inválida!");
                i--;
                continue;
            }
            if (!TIPOS_ACEITOS.contains(partes[2])) {
                System.out.println("Tipo inválido!");
                i--;
                continue;
            }

            Campo campo = new Campo(
                    partes[0], partes[1], partes[2]
            );
            campos.add(campo);
        }

        System.out.println("\nNOME_CAMPO / VALOR / TIPO");

        for (Campo campo : campos) {
            System.out.printf("%s / %s / %s%n",
                    campo.getNome(),
                    campo.getValor(),
                    campo.getTipo());
        }

        System.out.println("\nJSON:");
        System.out.println(ConversorJSON.converter(campos));
        System.out.println("\nXML:");
        System.out.println(ConversorXML.converter(campos));
        System.out.println("\nYAML:");
        System.out.println(ConversorYAML.converter(campos));

        sc.close();
    }
}
