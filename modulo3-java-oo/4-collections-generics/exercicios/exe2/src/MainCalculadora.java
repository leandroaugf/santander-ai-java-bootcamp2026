import java.util.List;
import java.util.Scanner;
import java.util.ArrayList;


public class MainCalculadora {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite os números da operação no formato [n1,n2]: ");
        String in = sc.next();

        System.out.print("Digite a operação ('soma', 'sub'): ");
        String op = sc.next();

        List<Integer> numeros = new ArrayList<>();
        String[] inFormat = in.split(",");

        for (String e : inFormat)
            numeros.add(Integer.parseInt(e.trim())); // 'trim' remove espaços em branco

        System.out.println(numeros);
        if (op.equals ("soma"))  System.out.printf("%d + %d = %d", numeros.get(0), numeros.get(1), numeros.get(0)+numeros.get(1));
        else if(op.equals("sub")) System.out.printf("%d - %d = %d", numeros.get(0), numeros.get(1), numeros.get(0)-numeros.get(1));
        else System.out.print("Opção inválida.");



    }
}
