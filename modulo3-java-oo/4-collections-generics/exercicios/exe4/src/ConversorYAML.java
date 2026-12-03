import java.util.ArrayList;
public class ConversorYAML {
    public static String converter(ArrayList<Campo> campos) {
        String yaml = "";

        for (Campo campo : campos) {

            String valor = campo.getValor();
            switch (campo.getTipo()) {
                case "texto":
                case "data":
                case "data e hora":
                    valor = "\"" + valor + "\"";
                    break;
            }
            yaml += campo.getNome() + ": " + valor + "\n";
        }
        return yaml;
    }
}
