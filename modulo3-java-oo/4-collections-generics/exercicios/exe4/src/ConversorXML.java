import java.util.ArrayList;
public class ConversorXML {
    public static String converter(ArrayList<Campo> campos) {
        String xml = "<dados>\n";

        for (Campo campo : campos) {
            xml += "    <" + campo.getNome() + ">";
            xml += campo.getValor();
            xml += "</" + campo.getNome() + ">\n";
        }
        xml += "</dados>";
        return xml;
    }
}
