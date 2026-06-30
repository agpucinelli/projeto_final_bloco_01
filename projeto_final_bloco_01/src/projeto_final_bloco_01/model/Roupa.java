package projeto_final_bloco_01.model;

public class Roupa extends Produto {
	
	
	private String tamanho;
	private String cor;
	private int estoque;
	private float valor;
	
	

	public Roupa(int id, String nomeProduto, String tipo, String tamanho, String cor, int estoque, float valor) {
		super(id, nomeProduto, tipo);
		this.tamanho = tamanho;
		this.cor = cor;
		this.estoque = estoque;
		this.valor = valor;
	}



	public String getTamanho() {
		return tamanho;
	}



	public void setTamanho(String tamanho) {
		this.tamanho = tamanho;
	}



	public String getCor() {
		return cor;
	}



	public void setCor(String cor) {
		this.cor = cor;
	}



	public int getEstoque() {
		return estoque;
	}



	public void setEstoque(int estoque) {
		this.estoque = estoque;
	}



	public float getValor() {
		return valor;
	}



	public void setValor(float valor) {
		this.valor = valor;
	}



	

}
