public class Produto {
    private String nome;
    private double valor;

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getNome() {
        return nome;
    }

    public double getValor() {
        return valor;
    }

    @Override
    public String toString() {
        return "\n" + getNome().toUpperCase() + ": R$"+getValor() + "\n";
    }
}
