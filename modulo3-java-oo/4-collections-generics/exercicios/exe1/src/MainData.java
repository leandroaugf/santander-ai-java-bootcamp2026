import java.time.Period;
import java.util.Scanner;
import java.time.LocalDate;

public class MainData {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o seu nome: ");
        String nome = sc.next();
        System.out.print("Digite a sua data de nascimento [YYYY-mm-dd]: ");
        LocalDate dataNascimento = LocalDate.parse(sc.next());

        LocalDate dataAtual = LocalDate.now();
        Period idade = Period.between(dataNascimento, dataAtual);
        System.out.printf("Olá %s, você tem %d anos.", nome, idade.getYears());
    }
}