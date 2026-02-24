package campominado.model;

import java.util.ArrayList;
import java.util.List;

public class Campo {
	
	private int linha;
	private int coluna;
	
	private boolean aberto = false;
	private boolean minado = false;
	private boolean marcado = false;
	
	private List<Campo> vizinhos = new ArrayList<>();
	private List<CampoObservador> observadores = new ArrayList<>();
	//private final List<Campo> campos = new ArrayList<>();

	public Campo(int linha , int coluna) {
		this.linha = linha;
		this.coluna = coluna;
	}

	public void registrarObservador(CampoObservador observador){
		observadores.add(observador);
	}

	private void notificarObservadores(CampoEvento evento){
		observadores.stream().forEach(o->o.eventoOcorreu(this,evento));
	}
	
	public boolean adicionarVizinho(Campo vizinho) {
		boolean linhaDiferente = linha != vizinho.linha;
		boolean colunaDiferente = coluna != vizinho.coluna;
		boolean diagonal = linhaDiferente && colunaDiferente;
		
		int deltaLinha = Math.abs(linha - vizinho.linha);
		int deltaColuna = Math.abs(coluna - vizinho.coluna);
		int deltaGeral = deltaColuna + deltaLinha;
		
		if(deltaGeral == 1 && !diagonal) {
			vizinhos.add(vizinho);
			return true;
		}
		else if(deltaGeral == 2 && diagonal) {
			vizinhos.add(vizinho);
			return true;
		}
		else {
			return false;
		}
	}
	
	public void setAberto(boolean aberto) {
		this.aberto = aberto;
		if(aberto){
			notificarObservadores(CampoEvento.ABRIR);
		}
	}
	
	public boolean isAberto() {
		return this.aberto;
	}
	
	public boolean isFechado() {
		return !isAberto();
	}
	
	public void alternarMarcacao() {
		if(!this.aberto){
			this.marcado = !marcado;
			if(this.marcado){
				notificarObservadores(CampoEvento.MARCAR);
			}
			else{
				notificarObservadores(CampoEvento.DESMARCAR);
			}
		}
		
	}
	
	public boolean abrir() {
		if(!aberto && !marcado) {
			
			if(minado) {
				//throw new ExplosaoException();
				notificarObservadores(CampoEvento.EXPLODIR);
				return true;
			}
			setAberto(true);
			//notificarObservadores(CampoEvento.ABRIR);
			if(vizinhancaSegura()) {
				vizinhos.forEach(v->v.abrir());
			}
			return true;
		}
		else {
			return false;
		}
	}
		
	public boolean vizinhancaSegura() {
		return vizinhos.stream().noneMatch(v->v.minado);
	}
	
	public boolean isMarcado() {
		return this.marcado;
	}
	
	public void minar() {
		if(!this.minado) {
			this.minado = true;
		}
	}
	
	public boolean isMinado() {
		return this.minado;
	}

	public int getLinha() {
		return linha;
	}

	public int getColuna() {
		return coluna;
	}
	
	public boolean objetivoAlcancado() {
		boolean desvendado = !minado && aberto;
		boolean protegido = minado && marcado;
		return desvendado || protegido;
		
	}
	
	public int minasnaVizinhaca() {
		return (int) vizinhos.stream().filter(v -> v.minado).count();
	}
	
	public void reiniciar() {
		this.aberto = false;
		this.minado = false;
		this.marcado = false;
		notificarObservadores(CampoEvento.REINICIAR);
	}
	
	public String toString() {
		if(marcado && !aberto) {
			return "X";
		}
		else if(aberto && minado) {
			return "*";
		}
		else if(aberto && minasnaVizinhaca() > 0) {
			return Long.toString(minasnaVizinhaca());
		}
		else if(aberto) {
			return " ";
		}
		else {
			return "?";
		}
	}

	public void eventoOcorreu(Campo campo, CampoEvento evento){
		if(evento == CampoEvento.EXPLODIR){
			System.out.println("Perdeu...");
			//notificarObservadores(false);
		}
		else if(objetivoAlcancado()){
			System.out.println("Ganhou!!");
			//notificarObservadores(true);
		}
	}
}
