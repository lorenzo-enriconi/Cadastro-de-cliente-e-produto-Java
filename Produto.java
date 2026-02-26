package atv;

public class Produto {
	
	private int cod;
	private String descricao;
	private double valor;
	
    public int getCodigo() {
        return cod;
    }

    public void setCod(int cod) {
        this.cod = cod;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public double desconto(double porcentagem) {
        double valorDesconto = valor * (porcentagem / 100);
        return valor - valorDesconto;
    }
}