import java.awt.*;
import javax.swing.*;
import java.util.List;
import java.util.ArrayList;

public class Principal extends JFrame
{
    private List<Objeto> objetosCena;
    private PainelDesenho painelDesenho;
    private PainelTimeline painelTimeLine;
    private PainelFerramentas painelFerramenta;
    private PainelPropriedade painelPropriedade;

    private Objeto objetoSelecionado;
    private int frameAtual, totalFrames = 60;
    private boolean reproduzido = false;
    private  Timer temporizador; 

    private String ferramentaAtual = "Selecionar";

    public Principal()
    {
        setTitle("Criador de Animacoes");
        objetosCena = new ArrayList<>();

        configurarJanela();
        inicializarComponentes();
        configurarTemporizador();
        setVisible(true);
    }

    public void configurarJanela()
    {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 600);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);
    }

    public void inicializarComponentes()
    {
        painelDesenho = new PainelDesenho(this);
        painelFerramenta = new PainelFerramentas(this);
        painelTimeLine = new PainelTimeline(this);
        painelPropriedade = new PainelPropriedade(this);

        add(painelFerramenta, BorderLayout.NORTH);
        add(painelDesenho, BorderLayout.CENTER);
        add(painelTimeLine, BorderLayout.SOUTH);
        add(painelPropriedade, BorderLayout.EAST);
    }

    public void configurarTemporizador()
    {
        temporizador = new Timer(1000 / 24, e ->{
            if(reproduzido)
            {
                frameAtual = (frameAtual + 1) % totalFrames;
                painelTimeLine.setFrameAtual(frameAtual);
                atualizarAnimacao();
                painelDesenho.repaint();
            }
        });
        temporizador.start();
    }

    public void atualizarAnimacao()
    {
        for (Objeto objeto: objetosCena) {
            objeto.atualizarParaFrame(frameAtual);
        }
    }

    // metodos getters
    public List<Objeto> getObjetoCena()
    {
        return objetosCena;
    }

    public Objeto getObjetoSelecionado()
    {
        return objetoSelecionado;
    }

    public int getFrameAtual()
    {
        return frameAtual;
    }

    public int getTotalFrame()
    {
        return totalFrames;
    }

    public String getFerramentaAtual()
    {
        return ferramentaAtual;
    }

    public boolean getReproduzindo()
    {
        return reproduzido;
    }

    // metodos setters
    public void setObjetoSelecionado(Objeto objeto)
    {
        this.objetoSelecionado = objeto;
        painelPropriedade.atualizarPropriedades(objeto);
    }

    public void setFrameAtual(int frame)
    {
        this.frameAtual = frame;
        painelTimeLine.setFrameAtual(frame);
        atualizarAnimacao();
        painelDesenho.repaint();
    }

    public void setTotalFrame(int totalFrames)
    {
        this.totalFrames = totalFrames;
        painelTimeLine.repaint();
    }

    public void setFerramentaAtual(String ferramenta)
    {
        this.ferramentaAtual = ferramenta;
        painelDesenho.repaint();
    }

    public void setReproduzindo(boolean reproduzido)
    {
        this.reproduzido = reproduzido;
    }

    public void limparCena()
    {
        objetosCena.clear();
        objetoSelecionado = null;
        painelPropriedade.atualizarPropriedades(null);
        painelDesenho.repaint();
        painelTimeLine.repaint();
    }

    public static void main(String[] args) 
    {
        new Principal();
    }
}
