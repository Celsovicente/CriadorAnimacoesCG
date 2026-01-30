import javax.swing.*;
import java.awt.*;

public class PainelFerramentas extends JPanel 
{
    private Principal aplicacao;
    private JButton selecionarBtn, retanguloBtn, circuloBtn, playBtn, pauseBtn, 
    frameAnteriorBtn, frameSeguinteBtn, limparBtn, novoFrameBtn, removerBtn;

    public PainelFerramentas(Principal aplicacao)
    {
        this.aplicacao = aplicacao;
        setBackground(new Color(220, 220, 225));
        setPreferredSize(new Dimension(1100, 50));
        setLayout(new FlowLayout(FlowLayout.LEFT, 10, 5));
        
        criarBotoesFerramentas();
        criarBotoesAnimacao();
        criarBotoesAcoes();
        configurarListeners();
    }

    public void criarBotoesFerramentas()
    {
        add(new JLabel("Ferramentas"));

        // botões das ferramentas
        selecionarBtn = criarBotaoFerramenta("Selecionar", "selecionar");
        retanguloBtn = criarBotaoFerramenta("Retangulo", "retangulo");
        circuloBtn = criarBotaoFerramenta("Circulo", "circulo");

        add(selecionarBtn);
        add(retanguloBtn);
        add(circuloBtn);

        // separador
        add(Box.createHorizontalStrut(20));
    }

    public void criarBotoesAnimacao()
    {
        add(new JLabel("Animação: "));

        frameAnteriorBtn = criarBotaoAcao("Anterior");
        playBtn = criarBotaoAcao("Play");
        pauseBtn = criarBotaoAcao("Pause");
        frameSeguinteBtn = criarBotaoAcao("Seguinte");

        add(frameAnteriorBtn);
        add(playBtn);
        add(pauseBtn);
        add(frameSeguinteBtn);

        // separador
        add(Box.createHorizontalStrut(20));
    }

    public void criarBotoesAcoes()
    {
        add(new JLabel("Acoes"));

        novoFrameBtn = criarBotaoAcao("Novo Frame");
        removerBtn = criarBotaoAcao("Remover Frame");
        limparBtn = criarBotaoAcao("Limpar");

        add(novoFrameBtn);
        add(removerBtn);
        add(limparBtn);
    }

    public JButton criarBotaoFerramenta(String texto, String ferramenta)
    {
        JButton botao = new JButton(texto);
        botao.setPreferredSize(new Dimension(100, 30));
        botao.putClientProperty("ferramenta", ferramenta);
        botao.setFocusable(false);
        return botao;
    }

    public JButton criarBotaoAcao(String texto)
    {
        JButton botao = new JButton(texto);
        botao.setPreferredSize(new Dimension(100, 30));
        botao.setFocusPainted(false);
        return botao;
    }

    public void configurarListeners()
    {
        selecionarBtn.addActionListener(e ->{
            aplicacao.setFerramentaAtual("Selecionar");
            atualizarAparenciaBotoesFerramentas();
        });

        retanguloBtn.addActionListener(e ->{
            aplicacao.setFerramentaAtual("Selecionar");
            atualizarAparenciaBotoesFerramentas();
        });

        circuloBtn.addActionListener(e ->{
            aplicacao.setFerramentaAtual("Selecionar");
            atualizarAparenciaBotoesFerramentas();
        });

        playBtn.addActionListener(e ->{
            aplicacao.setReproduzindo(true);
            playBtn.setEnabled(false);
            pauseBtn.setEnabled(true);
        });

        pauseBtn.addActionListener(e ->{
            aplicacao.setReproduzindo(false);
            playBtn.setEnabled(true);
            pauseBtn.setEnabled(false);
        });

        frameAnteriorBtn.addActionListener(e ->{
            int frameAtual = aplicacao.getFrameAtual();
            int novoFrame = Math.max(0, frameAtual - 1);
            aplicacao.setFrameAtual(novoFrame);
        });

        frameSeguinteBtn.addActionListener(e ->{
            int frameAtual = aplicacao.getFrameAtual();
            int totalFrames = aplicacao.getTotalFrame();
            int novoFrame = Math.max(totalFrames - 1, frameAtual + 1);
            aplicacao.setFrameAtual(novoFrame);
        });

        // ações
        novoFrameBtn.addActionListener(e ->{
            Objeto obj = aplicacao.getObjetoSelecionado();
            if(obj != null)
            {
                obj.adicionarKeyFrame(aplicacao.getFrameAtual());
                JOptionPane.showMessageDialog(this, "KeyFrame adicionado no frame atual",
                    "KeyFrame", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        removerBtn.addActionListener(e ->{
            JOptionPane.showMessageDialog(this, "Para remover keyframes, recrie o objeto.\n"
            + "Esta é uma versão simplificada do aplicativo.", "Funcionalidade Limitada", 
            JOptionPane.WARNING_MESSAGE);
        });

        limparBtn.addActionListener(e ->{
            int confirmacao = JOptionPane.showConfirmDialog(this, "Tem certeza que deseja limpar toda a cena?\n" +
                "Todos os objetos serão removidos.","Confirmar Limpeza", JOptionPane.YES_NO_OPTION);
            
            if (confirmacao == JOptionPane.YES_OPTION) 
                {
                    aplicacao.limparCena();
                }
        });
    }

    public void atualizarAparenciaBotoesFerramentas()
    {
        String ferramentaAtual = aplicacao.getFerramentaAtual();
        Color corAtiva = new Color(180, 200, 225);
        Color corInativa = Color.WHITE;

        selecionarBtn.setBackground(ferramentaAtual.equals("selecionar") ? corAtiva : corInativa);
        retanguloBtn.setBackground(ferramentaAtual.equals("selecionar") ? corAtiva : corInativa);
        circuloBtn.setBackground(ferramentaAtual.equals("selecionar") ? corAtiva : corInativa);
    }
}