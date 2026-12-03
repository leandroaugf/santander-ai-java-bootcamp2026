import java.util.ArrayList;
public class ConversorJSON {
    public static String converter(ArrayList<Campo> campos) {

        String json = "{\n";
        for (int i = 0; i < campos.size(); i++) {
            Campo campo = campos.get(i);
            json += "  \"" + campo.getNome() + "\": ";

            switch (campo.getTipo()) {
                case "texto":
                case "data":
                case "data e hora":
                    json += "\"" + campo.getValor() + "\"";
                    break;
                case "inteiro":
                case "flutuante":
                case "booleano":
                    json += campo.getValor();
                    break;
            }
            if (i < campos.size() - 1)
                json += ",";

            json += "\n";
        }
        return json + "}";
    }
}