package campominado.view;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Scanner;

import campominado.exception.ExplosaoException;
import campominado.exception.SairException;
import campominado.model.Tabuleiro;

public class TabuleiroView {
	private Tabuleiro tabuleiro;
	private Scanner input = new Scanner(System.in);

	public TabuleiroView(Tabuleiro tabuleiro) {
		super();
		this.tabuleiro = tabuleiro;
		
		executarJogo();
	}
	
	public void executarJogo() {
		try {
			boolean continuar = true;
			while(continuar) {
				ciclodoJogo();
				System.out.println("Outra partida? (S/n) ");
				String ans = input.nextLine();
				if("n".equalsIgnoreCase(ans)) {
					continuar = false;
				}
				else {
					tabuleiro.reiniciar();
				}
			}
		}
		catch(SairException e) {
			System.out.println("Tchau!");
		}
		finally {
			input.close();
		}
	}
	
	public void ciclodoJogo() {
		try {
			while(!tabuleiro.objetivoAlcancado()) {
				System.out.println(tabuleiro);
				
				String digitado = capturarValorDigitado("Digite (x,y): ");
				//System.out.println(Arrays.toString(digitado.split(",")));
				Iterator<Integer> xy = Arrays.stream(digitado.split(","))
				.map(e->Integer.parseInt(e.trim())).iterator();
				//System.out.println(xy.next());
				//System.out.println(xy.next());
				digitado = capturarValorDigitado("1 - Abrir ou 2 - (Des)Marcar? ");
				if("1".equalsIgnoreCase(digitado)) {
					tabuleiro.abrir(xy.next(), xy.next());
				}
				else if("2".equalsIgnoreCase(digitado)) {
					tabuleiro.alterarMarcacao(xy.next(), xy.next());
				}
				
			}
			System.out.println(tabuleiro);
			System.out.println("Voce ganhou!!");
		}
		catch(ExplosaoException e) {
			System.out.println(tabuleiro);
			System.out.println("Voce perdeu!");
		}
	}
	
	public String capturarValorDigitado(String text) {
		System.out.println(text);
		String digitado = input.nextLine();
		
		if("sair".equalsIgnoreCase(digitado)) {
			throw new SairException();
		}
		return digitado;
	}
}
