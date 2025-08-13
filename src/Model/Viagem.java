package Model;

public class Viagem {
    private int id;
    private String destino;
    private String data;
    private double preco;

    public Viagem(int id, String destino, String data, double preco) {
        this.id = id;
        this.destino = destino;
        this.data = data;
        this.preco = preco;
    }

    public int getId() { return id; }
    public String getDestino() { return destino; }
    public String getData() { return data; }
    public double getPreco() { return preco; }

    public void setDestino(String destino) { this.destino = destino; }
    public void setData(String data) { this.data = data; }
    public void setPreco(double preco) { this.preco = preco; }
}