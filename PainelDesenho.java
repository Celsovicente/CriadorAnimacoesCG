import java.awt.event.*;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class PainelDesenho extends JPanel
{
    private Principal aplicacao;
    private Point pontoArrastarInicio;
    private boolean arrastando = false;

    public PainelDesenho(Principal aplicacao)
    {
        this.aplicacao = aplicacao;
        setBackground(new Color(250, 250, 250));
        setPreferredSize(new Dimension(600, 500));
        configurarListenerMouse();
    }

    private void configurarListenerMouse()
    {
        addMouseListener(new MouseAdapter()
        {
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
                processarArrastoMouse(e);
            }
        });
    }

    private void processarCliqueMouse(MouseEvent e)
    {
        List<Objeto> objetos = aplicacao.getObjetoCena();
        String ferramenta = aplicacao.getFerramentaAtual();
        
        Objeto objetoClicado = encontrarObjetoNoPonto(e.getPoint(), objetos);

        if (objetoClicado != null)
        {
            aplicacao.setObjetoSelecionado(objetoClicado);
            if (ferramenta.equalsIgnoreCase("Selecionar") || ferramenta.equalsIgnoreCase("Circulo"))
            {
                iniciarArrasto(e.getPoint());
            }
        }
        else
        {
            if(ferramenta.equals("Retangulo") || ferramenta.equals("Circulo"))
            {
                criarNovoObjeto(e);
            }
            else
            {
                 aplicacao.setObjetoSelecionado(null);
            }
        }
        repaint();
    }

    private Objeto encontrarObjetoNoPonto(Point ponto, List<Objeto> objetos)
    {
        for(int i = objetos.size() - 1; i >= 0 ; i--)
        {
            Objeto objeto =  objetos.get(i);
            if(objeto.contemPonto(ponto))
            {
                return objeto;
            }
        }
        return null;
    }
    
    private void criarNovoObjeto(MouseEvent e) 
    {
        String ferramenta = aplicacao.getFerramentaAtual();
        Objeto novoObj;
        
        Color corAleatoria = new Color(  
            (int)(Math.random() * 200 + 55), 
            (int)(Math.random() * 200 + 55),
            (int)(Math.random() * 200 + 55)
        );
        
        if (ferramenta.equals("retangulo")) 
        {
            novoObj = new Objeto("retangulo", e.getX() - 50, e.getY() - 40, 100, 80);
        } 
        else 
        {
            novoObj = new Objeto("circulo", e.getX() - 50, e.getY() - 50, 100, 100);
        }
        
        novoObj.setCor(corAleatoria);
        aplicacao.getObjetoCena().add(novoObj);
        aplicacao.setObjetoSelecionado(novoObj);
    }
    
    public void iniciarArrasto(Point ponto)
    {
        pontoArrastarInicio = ponto;
        arrastando = true;
        setCursor(Cursor.getPredefinedCursor(Cursor.MOVE_CURSOR));
    }

    public void processarArrastoMouse(MouseEvent e)
    {
         if (arrastando && aplicacao.getObjetoSelecionado() != null && pontoArrastarInicio != null) 
        {
            Objeto obj = aplicacao.getObjetoSelecionado();
            
            // Calcula o deslocamento
            int dx = e.getX() - pontoArrastarInicio.x;
            int dy = e.getY() - pontoArrastarInicio.y;
            
            // Move o objeto
            obj.setPosicao(obj.getX() + dx, obj.getY() + dy);
            
            // Atualiza o ponto de início para o próximo movimento
            pontoArrastarInicio = e.getPoint();
            repaint();
        }
    }

    public void finalizarArrasto()
    {
        if(arrastando && pontoArrastarInicio != null && aplicacao.getObjetoSelecionado() != null)
        {
            aplicacao.getObjetoSelecionado().adicionarKeyFrame(aplicacao.getFrameAtual());
        }
        arrastando = false;
        setCursor(Cursor.getDefaultCursor());
        pontoArrastarInicio = null;
    }

    @Override
    protected void paintComponent(Graphics a)
    {
        super.paintComponent(a);
        Graphics2D grafico = (Graphics2D) a;
        
        grafico.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        desenharGrade(grafico);
        desenharObjetos(grafico);
        desenharSelecao(grafico);
        desenharInformacoes(grafico);
    }

    public void desenharGrade(Graphics2D grafico)
    {
        grafico.setColor(new Color(240, 240, 240));

        // linhas verticais
        for(int i = 0 ; i < getWidth(); i += 20)
            grafico.drawLine(i, 0, i, getHeight());

        // linhas horizontais
        for(int i = 0 ; i < getHeight(); i += 20)
            grafico.drawLine(0, i, getWidth(), i);
    }

    public void desenharObjetos(Graphics2D grafico)
    {
        for(Objeto objeto: aplicacao.getObjetoCena())
        {
            objeto.desenhar(grafico);
        }
    }

    public void desenharSelecao(Graphics2D grafico) 
    {
        Objeto selecionado = aplicacao.getObjetoSelecionado();
        if (selecionado != null) 
        {
            grafico.setColor(Color.BLUE);
            float[] padrao = {4, 4};
            grafico.setStroke(new BasicStroke(1, BasicStroke.CAP_BUTT,
                    BasicStroke.JOIN_BEVEL, 0, padrao, 0));

            Rectangle limites = selecionado.getLimites();
            grafico.drawRect(limites.x - 4, limites.y - 4,
                    limites.width + 8, limites.height + 8);

            Point centro = selecionado.getCentro();
            grafico.setColor(Color.GREEN);
            grafico.fillOval(centro.x - 3, centro.y - 3, 6, 6);
        }
    }

    public void desenharInformacoes(Graphics2D grafico)
    {
        grafico.setColor(Color.black);
        grafico.drawString("Frame: " +(aplicacao.getFrameAtual() + 1) + "/ " +aplicacao.getTotalFrame(), 10, 40);
        grafico.drawString("Ferramenta: " +aplicacao.getFerramentaAtual(), 10, 40);
        grafico.drawString("Objetos: " +aplicacao.getObjetoCena().size(), 10, 60);
    }
}
