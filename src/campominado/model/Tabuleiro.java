package campominado.model;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;

import campominado.exception.ExplosaoException;

public class Tabuleiro implements CampoObservador{
	private final int linhas;
	private final int colunas;
	private final int minas;

	private final List<Campo> campos = new ArrayList<>();
	private final List<Consumer<ResultadoEvento>> observadores = new ArrayList<>();
	
	public Tabuleiro(int linhas, int colunas, int minas) {
		super();
		this.linhas = linhas;
		this.colunas = colunas;
		this.minas = minas;
		gerarCampos();
		associarVizinhos();
		sortearMinas();
	}

	public void paraCadaCampo(Consumer<Campo> funcao){
		campos.forEach(funcao);
	}

	public void registrarObservador(Consumer<ResultadoEvento> observador){
		observadores.add(observador);
	}

	public void notificarObservador(boolean resultado){
		observadores.stream().forEach(o->o.accept(new ResultadoEvento(resultado)));
	}
	
	public void abrir(int linha, int coluna) {
		try {
			campos.parallelStream()
			.filter(c->c.getLinha() == linha && c.getColuna() == coluna)
			.findFirst()
			.ifPresent(c->c.abrir());
		}
		catch(ExplosaoException e) {
			campos.forEach(c->c.setAberto(true));
			throw e;
		}
	}

	private void mostrarMinas(){
		campos.stream()
		.filter(c->c.isMinado())
		.filter(c->!c.isMarcado())
		.forEach(c->c.setAberto(true));
	}
	
	public void alterarMarcacao(int linha, int coluna) {
		campos.parallelStream()
		.filter(c->c.getLinha() == linha && c.getColuna() == coluna)
		.findFirst()
		.ifPresent(c->c.alternarMarcacao());
	}
	
	public void gerarCampos() {
		for(int linha = 0; linha < linhas; linha++) {
			for(int coluna = 0; coluna < colunas; coluna++) {
				Campo campo = new Campo(linha,coluna);
				campo.registrarObservador(this);
				campos.add(campo);
			}
		}
		
	}
	public void associarVizinhos() {
		for(Campo c1: campos) {
			for(Campo c2: campos) {
				c1.adicionarVizinho(c2);
			}
		}
	}
	public void sortearMinas() {
		Long minasArmadas = 0L;
		Predicate<Campo> minado = c->c.isMinado();
		
		while(minasArmadas < this.minas) {
			int random = (int) (Math.random() * campos.size());
			campos.get(random).minar();
			minasArmadas = campos.stream().filter(minado).count();
		}
	}
	
	public boolean objetivoAlcancado() {
		return campos.stream().allMatch(c->c.objetivoAlcancado());
	}
	
	public void reiniciar() {
		campos.stream().forEach(c->c.reiniciar());
		sortearMinas();
	}

	public int getLinhas(){
		return this.linhas;
	}

	public int getColunas(){
		return this.colunas;
	}

	public int getMinas(){
		return this.minas;
	}
	
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("  ");
		for(int c = 0; c < colunas; c++) {
			sb.append(" ");
			sb.append(c);
			sb.append(" ");
		}
		sb.append("\n");
		int i = 0;
		for(int l = 0; l < linhas; l++) {
			sb.append(l);
			sb.append(" ");
			for(int c = 0; c < colunas; c++) {
				sb.append(" ");
				sb.append(campos.get(i));
				sb.append(" ");
				i++;
			}
			sb.append("\n");
		}
		
		
		return sb.toString();
	}

	public void eventoOcorreu(Campo campo, CampoEvento evento){
		if(evento == CampoEvento.EXPLODIR){
			//System.out.println("BOMBA EXPLODIU!");
			mostrarMinas();
			notificarObservador(false);
		}
		else if(objetivoAlcancado()){
			//System.out.println("Ganhou...");
			notificarObservador(true);
		}
	}
}
