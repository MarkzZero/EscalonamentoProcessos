package model;

public class Processo {
	String nome;
	int QtdRetornos;
	
	public Processo(String nome, int QtdRetornos) {
		this.nome = nome;
		this.QtdRetornos = QtdRetornos;
	}
	
	public String getNome() {
		return nome;
	}
	
	public int getQtdRetornos() {
		return QtdRetornos;
	}
	
	public void setNome(String nome) {
		this.nome = nome;
	}
	
	public void setQtdRetornos(int qtdRetornos) {
		QtdRetornos = qtdRetornos;
	}
	
	public void decrementa() {
		QtdRetornos--;
	}
	
	@Override
	public String toString() {
		return "Nome: "+ nome + " Quantidade de retornos: " + QtdRetornos;
	}
}
