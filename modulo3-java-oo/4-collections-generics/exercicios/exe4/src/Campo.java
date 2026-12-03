public class Campo {
    private String nome;
    private String valor;
    private String tipo;

    public Campo() {this.nome = this.valor = this.tipo = "";}
    public Campo(String nome, String valor, String tipo) {
        this.nome = nome; this.valor = valor; this.tipo = tipo;
    }

    public String getNome() {
        return this.nome;
    }
    public String getValor() {
        return valor;
    }
    public String getTipo() {
        return tipo;
    }
}
