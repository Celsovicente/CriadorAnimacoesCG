import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseMotionAdapter;
import java.awt.event.MouseMotionListener;

import javax.swing.*;

public class PainelDesenho extends JPanel
{
    private Point pontoArrastarInicio;
    private boolean arrastando = false;

    public PainelDesenho()
    {
        setBackground(new Color(250, 250, 250));
        setPreferredSize(new Dimension(600, 500));
    }

    private void configurarListenerMouse(){
        addMouseListener(new MouseAdapter(){
            @Override
            public void mousePressed(MouseEvent e)
            {
                processarCliqueMouse(e);
            }

            @Override
            public void mouseReleased(MouseEvent e)
            {
                finalizarArrasto();
            }
        });

        addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent e)
            {
                processarArrastoMouse();
            }
        });
    }

    private processarCliqueMouse(MouseEvent e)
    {
        List<ObjetoCena> objeto = aplicacao.getObjetosCena();
        
    }

}
