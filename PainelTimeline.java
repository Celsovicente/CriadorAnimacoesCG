import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class PainelTimeLine extends JPanel
{
    private Principal aplicacao;
    private int larguraFrame = 20;
    
    public PainelTimeLine(Principal aplicacao)
    {
        this.aplicacao = aplicacao;
        setBackground(new Color(230, 230, 235));
        setPreferredSize(new Dimension(800, 120));
        configurarListenerMouse();
    }

    private void configurarListenerMouse()
    {
        addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent e)
            {
                processarCliqueTimeLine(e);
            }
        });
    }

    private void processarCliqueTimeLine(MouseEvent e)
    {
        int frameClicado = e.getX() / larguraFrame;
        int totalFrames = aplicacao.getTotalFrames();

        if(frameClicado >= 0 && frameClicado < totalFrames)
        {
            aplicacao.setFrameAtual(frameClicado);
            repaint();
        }
    }

    public void setFrameAtual(int frame)
    {
        repaint();
    }

    @Override
    public void paint(Graphics a)
    {
        Graphics2D grafico = (Graphics2D) a;

        desenharEscalaTempo(grafico);
        desenharKeyFrames(grafico);
        desenharIndicadorFrameAtual(grafico);
    }

    private void desenharEscalaTempo(Graphics2D grafico)
    {
        grafico.setColor(Color.Black);
        int totalFrames = aplicacao.getTotalFrames();

        for(int i = 0; i < totalFrames; i++)
        {
            int x = i * larguraFrame;

            if(i % 5 == 0)
            {
                // a cada 5 frames
                grafico.drawLine(x, 20, x, 40);
                grafico.drawString(String.valueOf(i+1), x - 5, 15);
            }
            else
            {
                grafico.drawLine(x, 30, x, 60);
            }
        }
    }

    private void desenharKeyFrames(Graphics2D grafico)
    {
        java.util.List<Objeto> objeto = aplicacao.getObjeto();
        //posição inicial para os keyframes, altura para os keyframes
        int yBase = 50, alturaCamada;

        for(int i = 0; i < objeto.size(); i++)
        {
            Objeto obj = objeto.get(i);
            int y = yBase + i * alturaCamada;

            //usando a cor do objeto para o keyframe
            grafico.setColor(obj.getCor());

             for (int frame = 0; frame < aplicacao.getTotalFrames(); frame++) 
             {
                if (obj.temKeyFrameOrNot(frame)) 
                {
                    int x = frame * larguraFrame;
                    
                    // Desenha um diamante para representar o keyframe
                    Polygon diamante = new Polygon();
                    diamante.addPoint(x, y - 4); // Topo
                    diamante.addPoint(x + 4, y); // Direita
                    diamante.addPoint(x, y + 4); // Base
                    diamante.addPoint(x - 4, y); // Esquerda
                    
                    grafico.fill(diamante);
                    grafico.setColor(Color.BLACK);
                    grafico.draw(diamante);
                    grafico.setColor(obj.getCor());
                }
            }
        }
    }   

    private void desenharIndicadorFrameAtual(Graphics2D grafico)
    {
        int frameAtual = aplicacao.getFrameAtual();
        int x = frameAtual * larguraFrame;

        grafico.setColor(Color.RED);
        int[] xPoints = {x, x - 6, x + 6};
        int[] yPoints = {0, 12, 12};
        grafico.fillPolygon(xPoints, yPoints, 3);

        //linha vertical através de toda a timeline
        grafico.drawLine(x, 15, x, getHeight());

        // número do frame atual na base
        grafico.setColor(Color.BLACK);        
        grafico.drawString("" +(frameAtual + 1), x - 5, getHeight() - 5);
    }
}