import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class PainelTimeline extends JPanel
{
    private Principal aplicacao;
    private int larguraFrame = 20;

    public PainelTimeline(Principal aplicacao)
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

    public void processarCliqueTimeLine(MouseEvent e)
    {
        int frameClicado = e.getX() / larguraFrame;
        int totalFrames = aplicacao.getTotalFrame();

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
    protected  void paintComponent(Graphics a)
    {
        super.paintComponent(a);
        Graphics2D grafico = (Graphics2D) a;

        desenharEscalaTempo(grafico);
        desenharKeyFrames(grafico);
        desenharIndicadorFrameAtual(grafico);
    }

    public void desenharEscalaTempo(Graphics2D grafico)
    {
        grafico.setColor(Color.black);
        int totalFrames = aplicacao.getTotalFrame();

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
        List<Objeto> objetos = aplicacao.getObjetoCena();
        int yBase = 50;
        int alturaCamada = 20;

        for (int i = 0; i < objetos.size(); i++) {
            Objeto obj = objetos.get(i);
            int y = yBase + i * alturaCamada;

            grafico.setColor(obj.getCor());

            for (int frame = 0; frame < aplicacao.getTotalFrame(); frame++) {
                if (obj.temKeyFrame(frame)) {
                    int x = frame * larguraFrame;

                    Polygon diamante = new Polygon();
                    diamante.addPoint(x, y - 4);
                    diamante.addPoint(x + 4, y);
                    diamante.addPoint(x, y + 4);
                    diamante.addPoint(x - 4, y);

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

        grafico.drawLine(x, 15, x, getHeight());

        grafico.setColor(Color.BLACK);
        grafico.drawString("" + (frameAtual + 1), x - 5, getHeight() - 5);
    }
}