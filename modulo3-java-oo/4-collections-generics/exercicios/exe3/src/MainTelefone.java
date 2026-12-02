import java.util.List;
import java.util.Scanner;

public class MainTelefone {
    public static final List<Integer> LISTA_PERMITIDOS = List.of(8, 9, 10, 11);

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String format = "";
        String numero = "";
        String telefone = "";

        do {
            telefone = "";
            System.out.print("Digite o seu número: ");
            numero = sc.next();

            for (int i=0; i<numero.length(); i++) {
                if (numero.charAt(i) >= '0' && numero.charAt(i) <= '9')
                    telefone += numero.charAt(i);
            }
        } while (!LISTA_PERMITIDOS.contains(telefone.length()));

        if (telefone.length() == 8) {
            format = telefone.substring(0,4) + '-' + telefone.substring(4,8);
        } else if (telefone.length() == 9) {
            format = telefone.substring(0,5) + '-' + telefone.substring(5, 9);
        } else if (telefone.length() == 10) {
            format = '(' + telefone.substring(0, 2) + ')'
                    + telefone.substring(2, 6) + '-' + telefone.substring(6, 10);
        } else if (telefone.length() == 11) {
            format = '(' + telefone.substring(0,2) + ')' // 31991112152
                    + telefone.substring(2, 7) + '-' + telefone.substring(7, 11);
        }

        System.out.println("O seu número formatado: " + format);


    }
}
