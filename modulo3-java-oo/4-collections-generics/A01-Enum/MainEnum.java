import java.util.Scanner;

public class MainEnum {
    static void main() {
        Scanner scanner = new Scanner(System.in);

        System.out.printf("1.soma%n2.subtração%n3.multiplicação%n4.divisão%nDigite uma opção: ");
        var option = scanner.nextInt();
        var selectedOption = OperationEnum.values()[option-1];

        System.out.printf("Digite o primeiro número: ");
        var num1=scanner.nextInt();
        System.out.printf("Digite o segundo número: ");
        var num2=scanner.nextInt();

        var result = selectedOption.getCalculate().apply(num1, num2);

        System.out.printf("%n%s %s %s = %s%n", num1, selectedOption.getSymbol(), num2, result);

    }

}
