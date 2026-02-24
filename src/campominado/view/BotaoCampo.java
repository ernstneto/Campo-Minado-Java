package campominado.view;

import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.SwingUtilities;

import campominado.model.Campo;
import campominado.model.CampoEvento;
import campominado.model.CampoObservador;

public class BotaoCampo extends JButton implements CampoObservador {
    private Campo campo;
    private final Color BG_PADRAO = new Color(184,184,184);
    //private final Color BG_MARCADO = new Color(8,179,247);
    private final Color BG_EXPLODIR = new Color(189,66,68);
    private final Color TEXTO_VERDE = new Color(0,100,0);

    public BotaoCampo(Campo campo){
        this.campo = campo;
        setBackground(BG_PADRAO);
        setOpaque(true);
        setBorder(BorderFactory.createBevelBorder(0));

        addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                if(SwingUtilities.isLeftMouseButton(e)){ 
                    campo.abrir();
                } else if(SwingUtilities.isRightMouseButton(e)) {
                    campo.alternarMarcacao();
                }
            }
        });
        campo.registrarObservador(this);

    }

    public void eventoOcorreu(Campo campo, CampoEvento evento){
        switch (evento) {
            case ABRIR:
                aplicarEstiloAbrir();
                break;
            case MARCAR:
                aplicarEstiloMarcar();
                break;
            case EXPLODIR:
                aplicarEstiloExplodir();
                break;
            default:
                aplicarEstiloPadrao();
                break;
        }
        SwingUtilities.invokeLater(() -> {
            repaint();
            validate();
        });
    }

    public void aplicarEstiloAbrir(){
        setBorder(BorderFactory.createLineBorder(Color.GRAY));
        if(campo.isMinado()){
            setBackground(BG_EXPLODIR);
            aplicarEstiloExplodir();
            return;
        }
        setBackground(BG_PADRAO);
        //setBorder(BorderFactory.createLineBorder(Color.GRAY));

        switch (campo.minasnaVizinhaca()) {
            case 1:
                setForeground(TEXTO_VERDE);
                break;
            case 2:
                setForeground(Color.BLUE);
                break;
            case 3:
                setForeground(Color.YELLOW);
                break;
            case 4:
                setForeground(Color.YELLOW);
                break;
            case 5:
                setForeground(Color.ORANGE);
                break;
            case 6:
                setForeground(Color.ORANGE);
                break;
            case 7:
                setForeground(Color.cyan);
                break;
            case 8:
                setForeground(Color.magenta);
                break;
            default:
                setForeground(Color.PINK);
                break;
        }
        String valor = !campo.vizinhancaSegura()? campo.minasnaVizinhaca() + "" : "" ;
        setText(valor);
    }

    public void aplicarEstiloMarcar(){
        setBackground(BG_PADRAO);
        setForeground(Color.RED);
        setText("🚩");
    }

    public void aplicarEstiloExplodir(){
        //setBackground(BG_PADRAO);
        //setForeground(Color.WHITE);
        setText("💣");
    }

    public void aplicarEstiloPadrao(){
        setBackground(BG_PADRAO);
        setBorder(BorderFactory.createBevelBorder(0));
        setText("");
    }
}
