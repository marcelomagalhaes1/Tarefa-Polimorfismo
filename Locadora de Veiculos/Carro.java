public abstract class Carro {

    private String marca;
    private String modelo;
    private String placa;
    private int ano;
    private double valorLocacao;
    private double valorMulta;
    private boolean disponivel;

    public Carro(String marca, String modelo, String placa, int ano, double valorLocacao, double valorMulta) {
        this.marca = marca;
        this.modelo = modelo;
        this.placa = placa;
        this.ano = ano;
        this.valorLocacao = valorLocacao;
        this.valorMulta = valorMulta;
        this.disponivel = true;
    }

    public double calcularTotal(int renovacoes) {
        double total = valorLocacao + (renovacoes * valorMulta);
        return total;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public String getPlaca() {
        return placa;
    }

    public int getAno() {
        return ano;
    }

    public double getValorLocacao() {
        return valorLocacao;
    }

    public double getValorMulta() {
        return valorMulta;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean d) {
        this.disponivel = d;
    }

    @Override
    public String toString() {
        return marca + " " + modelo + " - placa: " + placa + " ano: " + ano + " valor: R$" + valorLocacao;
    }
}
