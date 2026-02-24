package campominado.view;

import javax.swing.JFrame;

import campominado.model.Tabuleiro;

public class TelaPrincipal extends JFrame{
    
    public TelaPrincipal(){
        Tabuleiro tabuleiro = new Tabuleiro(16,30,50);
        PainelTabuleiro painelTabuleiro = new PainelTabuleiro(tabuleiro);

        add(painelTabuleiro);
        
        setTitle("Campo Minado");
        setSize(690,440);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setVisible(true);
    }
    public static void main(String[] args) {
        new TelaPrincipal();
    }
}
