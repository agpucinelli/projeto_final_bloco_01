package projeto_final_bloco_01.model;

public class Calcado extends Produto {
	
	public Calcado(int id, String nomeProduto, String tipo) {
		super(id, nomeProduto, tipo);
		// TODO Auto-generated constructor stub
	}
	
	
	private String estilo;
	private String marca;
	private int tamanho;
	private float valor;
	
	
	public Calcado(int id, String nomeProduto, String tipo, String estilo, String marca, int tamanho, float valor) {
		super(id, nomeProduto, tipo);
		this.estilo = estilo;
		this.marca = marca;
		this.tamanho = tamanho;
		this.valor = valor;
	}
	
	public String getEstilo() {
		return estilo;
	}
	public void setEstilo(String estilo) {
		this.estilo = estilo;
	}
	public String getMarca() {
		return marca;
	}
	public void setMarca(String marca) {
		this.marca = marca;
	}
	public int getTamanho() {
		return tamanho;
	}
	public void setTamanho(int tamanho) {
		this.tamanho = tamanho;
	}
	public float getValor() {
		return valor;
	}
	public void setValor(float valor) {
		this.valor = valor;
	}
	
	
	

}
