package campominado;


import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import campominado.exception.ExplosaoException;
import campominado.model.Campo;

class CampoTest {
	private Campo campo;
	
	@BeforeEach
	void iniciarCampo() {
		campo = new Campo(3, 3);
	}
	@Test
	void testeNaoVizinho() {
		Campo vizinho = new Campo(5,5);
		boolean ans = campo.adicionarVizinho(vizinho);
		assertFalse(ans);
	}
	@Test
	void testeVizinhoRealDistanciaEsquerda() {
		Campo vizinho = new Campo(3,2);
		boolean ans = campo.adicionarVizinho(vizinho);
		assertTrue(ans);
		
	}
	@Test
	void testeVizinhoRealDistanciaDireita() {
		Campo vizinho = new Campo(3,4);
		boolean ans = campo.adicionarVizinho(vizinho);
		assertTrue(ans);
		
	}
	@Test
	void testeVizinhoRealDistanciaAcima() {
		Campo vizinho = new Campo(2,3);
		boolean ans = campo.adicionarVizinho(vizinho);
		assertTrue(ans);
		
	}
	@Test
	void testeVizinhoRealDistanciaEmbaixo() {
		Campo vizinho = new Campo(4,3);
		boolean ans = campo.adicionarVizinho(vizinho);
		assertTrue(ans);
		
	}
	@Test
	void testeVizinhoRealDistanciaDiagonalEsquerdaAcima() {
		Campo vizinho = new Campo(2,2);
		boolean ans = campo.adicionarVizinho(vizinho);
		assertTrue(ans);
		
	}
	@Test
	void testeVizinhoRealDistanciaDiagonalDireitaAcima() {
		Campo vizinho = new Campo(2,4);
		boolean ans = campo.adicionarVizinho(vizinho);
		assertTrue(ans);
		
	}
	@Test
	void testeVizinhoRealDistanciaDiagonalEsquerdaEmbaixo() {
		Campo vizinho = new Campo(4,2);
		boolean ans = campo.adicionarVizinho(vizinho);
		assertTrue(ans);
		
	}
	@Test
	void testeVizinhoRealDistanciaDiagonalDireitaEmbaixo() {
		Campo vizinho = new Campo(4,4);
		boolean ans = campo.adicionarVizinho(vizinho);
		assertTrue(ans);
		
	}
	@Test
	void testeAlternarMarcacao() {
		campo.alternarMarcacao();
		assertTrue(campo.isMarcado());
	}
	@Test
	void testeValorPadraoMarcado() {
		campo.alternarMarcacao();
		assertTrue(campo.isMarcado());
	}
	@Test
	void testeAbrirNaoMinadoNaoMarcado() {
		//campo.alternarMarcacao();
		assertTrue(campo.abrir());
	}
	@Test 
	void testeAbrirNaoMinadoMarcado(){
		campo.alternarMarcacao();
		assertFalse(campo.abrir());
	}
	@Test
	void testeAbrirMinadoNaoMarcado() {
		//campo.alternarMarcacao();
		campo.minar();
		assertThrows(ExplosaoException.class, () -> {
			campo.abrir();
		});
		//assertFalse(campo.abrir());
	}
	@Test
	void testeAbrirMinadoMarcado() {
		campo.alternarMarcacao();
		campo.minar();
		//assertTrue(campo.abrir());
		//assertThrows(ExplosaoException.class, () -> {
		//	campo.abrir();
		//}
		//);
		assertFalse(campo.abrir());
	}
	@Test
	void testeAbrirComVizinhos() {
		ArrayList<Campo> vizinhos = new ArrayList<>();
		//esquerda
		//Campo vizinho1 = new Campo(2,2);
		vizinhos.add(new Campo(2,2));
		//assertTrue(campo.adicionarVizinho(vizinho1));
		//Campo vizinho2 = new Campo(2,3);
		vizinhos.add(new Campo(2,3));
		//assertTrue(campo.adicionarVizinho(vizinho2));
		//Campo vizinho3 = new Campo(2,4);
		vizinhos.add(new Campo(2,4));
		//assertTrue(campo.adicionarVizinho(vizinho3));
		//centro
		//Campo vizinho4 = new Campo(2,3);
		vizinhos.add(new Campo(2,3));
		//assertTrue(campo.adicionarVizinho(vizinho4));
		//Campo vizinho5 = new Campo(4,3);
		vizinhos.add(new Campo(4,3));
		//assertTrue(campo.adicionarVizinho(vizinho5));
		//direita
		//Campo vizinho6 = new Campo(2,4);
		vizinhos.add(new Campo(2,4));
		//assertTrue(campo.adicionarVizinho(vizinho6));
		//Campo vizinho7 = new Campo(3,4);
		vizinhos.add(new Campo(3,4));
		//assertTrue(campo.adicionarVizinho(vizinho7));
		//Campo vizinho8 = new Campo(4,4);
		vizinhos.add(new Campo(4,4));
		//assertTrue(campo.adicionarVizinho(vizinho8));
		for (Campo v : vizinhos) {
			assertTrue(campo.adicionarVizinho(v));
		}
		//assertFalse(campo.abrir());
	}
	@Test
	void testeMinasnaVizinhaca() {
		Campo v1 = new Campo(2,2);
		Campo v2 = new Campo(2,3);
		v1.minar();
		v2.minar();
		
		campo.adicionarVizinho(v1);
		campo.adicionarVizinho(v2);
		
		assertEquals(2, campo.minasnaVizinhaca());
	}
	@Test
	void testeFechado() {
		assertTrue(campo.isFechado());
	}
	@Test
	void testeAberto() {
		assertFalse(campo.isAberto());
	}
	
}
