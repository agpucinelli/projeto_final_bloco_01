package projeto_final_bloco_01.model;

public class Produto {
	
	
 private int id;
 private String nomeProduto;
 private String tipo;
 
 
 public Produto(int id, String nomeProduto, String tipo) {
	super();
	this.id = id;
	this.nomeProduto = nomeProduto;
	this.tipo = tipo;
}
 public int getId() {
	return id;
 }
 public void setId(int id) {
	this.id = id;
 }
 public String getNomeProduto() {
	return nomeProduto;
 }
 public void setNomeProduto(String nomeProduto) {
	this.nomeProduto = nomeProduto;
 }
 public String getTipo() {
	return tipo;
 }
 public void setTipo(String tipo) {
	this.tipo = tipo;
 }

 
 
}
