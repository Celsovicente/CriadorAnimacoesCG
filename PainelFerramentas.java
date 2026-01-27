import javax.swing.*;
import java.awt.*;

public class PainelFerramentas extends JPanel
{
    private JButton selecionarBtn, retanguloBtn, circuloBtn, playBtn, pauseBtn, 
    frameAnteriorBtn, frameSeguinteBtn, limparBtn, novoFrameBtn, removerBtn;

    public PainelFerramentas()
    {
        setBackground(new Color(220, 220, 225));
        setPreferredSize(new Dimension(1100, 50));
        setLayout(new FlowLayout(FlowLayout.LEFT, 10, 5));
        
        criarBotoesFerramentas();
        criarBotoesAnimacao();
        criarBotoesAcoes();
        configurarListeners();
    }

    private void criarBotoesFerramentas()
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

    private void criarBotoesAnimacao()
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

    private void criarBotoesAcoes()
    {
        add(new JLabel("Acoes"));

        novoFrameBtn = criarBotaoAcao("Novo Frame");
        removerBtn = criarBotaoAcao("Remover Frame");
        limparBtn = criarBotaoAcao("Limpar");

        add(novoFrameBtn);
        add(removerBtn);
        add(limparBtn);
    }

    private JButton criarBotaoFerramenta(String texto, String ferramenta)
    {
        JButton botao = new JButton(texto);
        botao.setPreferredSize(new Dimension(100, 30));
        botao.putClientProperty("ferramenta", ferramenta);
        botao.setFocusable(false);
        return botao;
    }

    private JButton criarBotaoAcao(String texto)
    {
        JButton botao = new JButton(texto);
        botao.setPreferredSize(new Dimension(100, 30));
        botao.setFocusPainted(false);
        return botao;
    }

    private void configurarListeners()
    {

    }

    private void atualizarAparenciaBotoesFerramentas()
    {
        String ferramentaAtual = aplicacao.getFerramentaAtual();
        Color corAtiva = new Color(180, 200, 225);
        Color corInativa = Color.WHITE;

        selecionarBtn.setBackground(ferramentaAtual.equals("selecionar") ? corAtiva : corInativa);
        retanguloBtn.setBackground(ferramentaAtual.equals("selecionar") ? corAtiva : corInativa);
        circuloBtn.setBackground(ferramentaAtual.equals("selecionar") ? corAtiva : corInativa);
    }
}