import java.util.List;
import java.util.ArrayList;

public class Main {
    private final static List<Integer> numbers = new ArrayList<>();

    private synchronized static void inc(int number) {
            numbers.add(number);
    }
    private synchronized static void show() {
        System.out.println(numbers);
    }

    public static void main(String[] args) {

        // INTERFACE RUNNABLE -> CRIA TAREFAS
        Runnable inc = () -> {
            for (int i = 0; i < 100_000; i++)
                inc(i);
        };

        Runnable dec = () -> {
            for (int i = 0; i<100;i++)
                inc(i);

        };

        Runnable show = () -> {
            for (int i = 0; i <  50; i++)
                show();
        };

        // CLASSE THREAD -> EXECUTA TAREFAS CRIADAS PELO RUNNABLE
        var execInc=new Thread(inc);
        execInc.start();
        execInc.setName("execInc");

        var execDec=new Thread(dec);
        execDec.start();
        execDec.setName("execDec");

        var execShow=new Thread(show);
        execShow.start();
        execShow.setName("execShow");

        System.out.println(execInc.getName());
        System.out.println(execDec.getName());
        System.out.println(execShow.getName());

    }
}
