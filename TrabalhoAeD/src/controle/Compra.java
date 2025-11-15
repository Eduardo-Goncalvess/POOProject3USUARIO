/* package TrabalhoAeD.controle;

import java.util.Date;

public class Compra {
    private int codigo;
    private Date data;
    private double valorTotal;
    private int quantidadeItens;

    public Compra(int codigo, Date data, double valorTotal, int quantidadeItens) {
        this.codigo = codigo;
        this.data = data;
        this.valorTotal = valorTotal;
        this.quantidadeItens = quantidadeItens;
    }

    public Compra(Compra outra) {
        this.codigo = outra.codigo;
        this.data = outra.data != null ? new Date(outra.data.getTime()) : null;
        this.valorTotal = outra.valorTotal;
        this.quantidadeItens = outra.quantidadeItens;
    }

    // Getters
    public int getCodigo() {
        return codigo;
    }

    public Date getData() {
        return data;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public int getQuantidadeItens() {
        return quantidadeItens;
    }

    @Override
    public String toString() {
        return String.format("%-6d | %-15s | R$ %-8.2f | %-8d",
                codigo,
                data != null ? data.toString().substring(0, 10) : "N/A",
                valorTotal,
                quantidadeItens);
    }
} */