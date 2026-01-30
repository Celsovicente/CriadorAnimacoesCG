import javax.swing.*;
import java.awt.*;
import  java.awt.event.*;
import javax.swing.event.*;

public class PainelPropriedade extends JPanel
{
    private Principal aplicacao;
    private JLabel labelTitulo;
    private JSpinner spinnerX, spinnerY, spinnerRotacao, spinnerEscala , spinnerOpacidade;
    private JButton adicionarFrameBtn, duplicarFrameBtn;
    private JComboBox corJCB;

    public PainelPropriedade(Principal aplicacao)
    {

        setBackground(new Color(245, 245, 250));
        setPreferredSize(new Dimension(280, 600));
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        inicializarComponentes();
        configurarLayout();
        configurarListener();
    }

    private void inicializarComponentes()
    {
        // titulo do painel
        labelTitulo = new JLabel("Propriedade do Objeto");
        labelTitulo.setFont(new Font("Arial", Font.BOLD, 13));
        labelTitulo.setAlignmentX(CENTER_ALIGNMENT);

        spinnerX = criarSpinner(0, -1000, 1000, 1, "px");
        spinnerY = criarSpinner(0, -1000, 1000, 1, "px");
        spinnerRotacao = criarSpinner(0, 0, 360, 1, "°");
        spinnerEscala = criarSpinner(100, 10, 500, 1, "%");
        spinnerOpacidade = criarSpinner(100, 0, 100, 1, "%");

        String[] cor = {"Vermelho", "Azul", "Branco", "Cinza", "Castanho", "Personalizar"};
        corJCB = new JComboBox<>(cor);
        corJCB.setMaximumSize(new Dimension(250, 25));

        adicionarFrameBtn = criarBotao("Adicionar KeyFrame", new Color(70, 130, 180));
        duplicarFrameBtn = criarBotao("Duplicar KeyFrame", new Color(34, 139, 34));
    }

    // criando um spinner com modelo númerico e sufixo opcional
    private JSpinner criarSpinner(int valor, int min, int max, int passo, String sufixo)
    {
        SpinnerNumberModel model = new SpinnerNumberModel(valor, min, max, passo);
        JSpinner spinner = new JSpinner(model);

        if(sufixo != null && !sufixo.isEmpty())
        {
            JSpinner.NumberEditor editor = new JSpinner.NumberEditor(spinner, "0" + sufixo);
            spinner.setEditor(editor);
        } 

        spinner.setMaximumSize(new Dimension(80, 25));
        return spinner;
    }

    private JButton criarBotao(String texto, Color fundo)
    {
        JButton botao = new JButton(texto);
        botao.setAlignmentX(CENTER_ALIGNMENT);
        botao.setMaximumSize(new Dimension(200, 30));
        botao.setBackground(fundo);
        botao.setForeground(Color.WHITE);
        botao.setFocusPainted(false);
        return botao;
    }

    private void configurarLayout()
    {
        // margem superior
        add(Box.createVerticalStrut(10));

        // titulo
        add(labelTitulo);
        add(Box.createVerticalStrut(15));

        // posição
        add(criarPainelRotulado("Posição X:", spinnerX));
        add(criarPainelRotulado("Posição Y:", spinnerY));
        add(Box.createVerticalStrut(10));

        // transformações
        add(criarPainelRotulado("Rotação:", spinnerRotacao));
        add(Box.createVerticalStrut(10));

        add(criarPainelRotulado("Escala: ",spinnerEscala));
        add(Box.createVerticalStrut(10));

        // aparencia
        add(criarPainelRotulado("Opacidade:", spinnerOpacidade));
        add(Box.createVerticalStrut(15));

        // Seletor de cor
        JPanel painelCor = new JPanel(new FlowLayout(FlowLayout.LEFT));
        painelCor.setBackground(getBackground()); 
        painelCor.setMaximumSize(new Dimension(250, 30));
        painelCor.add(new JLabel("Cor:"));
        painelCor.add(corJCB);
        add(painelCor);
        add(Box.createVerticalStrut(20));

        // botões de ação
        add(adicionarFrameBtn);
        add(Box.createVerticalStrut(10));
        add(duplicarFrameBtn);

        // espaço flexivel
        add(Box.createVerticalGlue());
    }

    private JPanel criarPainelRotulado(String texto, JComponent componente)
    {
        JPanel painel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        painel.setBackground(getBackground());
        painel.setMaximumSize(new Dimension(250, 30));

        JLabel label = new JLabel(texto);
        label.setPreferredSize(new Dimension(80, 20));
        painel.add(label);
        painel.add(componente);

        return painel;
    }

    private void configurarListener()
    {
        // listeners para os spinners
        spinnerX.addChangeListener(e -> atualizarPropriedadeDoObjeto());
        spinnerY.addChangeListener(e -> atualizarPropriedadeDoObjeto());
        spinnerRotacao.addChangeListener(e -> atualizarPropriedadeDoObjeto());
        spinnerEscala.addChangeListener(e -> atualizarPropriedadeDoObjeto());
        spinnerOpacidade.addChangeListener(e -> atualizarPropriedadeDoObjeto());

        // listenner do seletor de cores
        corJCB.addActionListener(e ->{
            Objeto objeto = aplicacao.getObjetoSelecionado();
            if(objeto != null)
            {
              String corSelecionada = (String) corJCB.getSelectedItem();
                Color novaCor = converterTextoParaCor(corSelecionada);
                if (novaCor != null) 
                {
                    objeto.setCor(novaCor);
                    // Atualiza a visualização
                    SwingUtilities.getWindowAncestor(this).repaint();   
                }
            }
        });

        adicionarFrameBtn.addActionListener(e ->{
            Objeto objeto = aplicacao.getObjetoSelecionado();

            if(objeto != null)
            {
                objeto.adicionarKeyFrame(aplicacao.getFrameAtual());
                JOptionPane.showMessageDialog(this, "KeyFrame adicionado no Frame"+(aplicacao.getFrameAtual() + 1),
                 "KeyFrame",JOptionPane.INFORMATION_MESSAGE);
            }
        });

        duplicarFrameBtn.addActionListener(e -> {
            Objeto objeto = aplicacao.getObjetoSelecionado();
            if (objeto != null) 
            {
                objeto.adicionarKeyFrame(aplicacao.getFrameAtual());
                JOptionPane.showMessageDialog(this, "Propriedades salvas como keyframe no frame " + 
                (aplicacao.getFrameAtual() + 1), "Keyframe Duplicado", JOptionPane.INFORMATION_MESSAGE);
            }
        });
    }

    private Color converterTextoParaCor(String texto) 
    {
        switch (texto) 
        {
            case "Vermelho":
                return Color.RED;
            case "Azul":
                return Color.BLUE;
            case "Branco":
                return Color.WHITE;
            case "Cinza":
                return Color.GRAY;
            case "Castanho":
                return Color.MAGENTA;
            case "Preto":
                return Color.BLACK;
            case "Verde":
                return Color.GREEN;
            case "Amarelo":
                return Color.YELLOW;
            case "Laranja":
                return Color.ORANGE;
            case "Lilas":
                return new Color(128, 0, 128);
            case "Personalizar":
                Color corPersonalizada = JColorChooser.showDialog(this, "Escolher cor", Color.WHITE);
                return corPersonalizada != null ? corPersonalizada : Color.WHITE;
            default:
                return Color.BLACK;
        }
     }

    public void atualizarPropriedadeDoObjeto()
    {
        Objeto objeto = aplicacao.getObjetoSelecionado();
        if (objeto != null) 
        {
            objeto.setX((int) spinnerX.getValue());
            objeto.setY((int) spinnerY.getValue());
            objeto.setRotacao((double) spinnerRotacao.getValue());
            objeto.setEscala((double) spinnerEscala.getValue() / 100.0);
            objeto.setOpacidade((int) spinnerOpacidade.getValue());
            
            // repaint na janela Principal
            SwingUtilities.getWindowAncestor(this).repaint();
        }
    }

    public void atualizarPropriedades(Objeto objeto)
    {
        if(objeto == null)
        {
            labelTitulo.setText("Nenhum Objeto Selecionado");
            desabilitarControles();
        }
        else
        {
            labelTitulo.setText("Objeto: " +objeto.getTipo());
            spinnerX.setValue(objeto.getX());
            spinnerY.setValue(objeto.getY());
            spinnerRotacao.setValue(objeto.getRotacao());
            spinnerEscala.setValue((int)(objeto.getEscala() * 100));
            spinnerOpacidade.setValue(objeto.getOpacidade());
            habilitarControles();
        }
    }

    public void habilitarControles()
    {
        spinnerX.setEnabled(true);
        spinnerY.setEnabled(true);
        spinnerOpacidade.setEnabled(true);
        spinnerEscala.setEnabled(true);
        spinnerRotacao.setEnabled(true);
        adicionarFrameBtn.setEnabled(true);
        duplicarFrameBtn.setEnabled(true);
        corJCB.setEnabled(true);
    }

    public void desabilitarControles()
    {
        spinnerX.setEnabled(false);
        spinnerY.setEnabled(false);
        spinnerOpacidade.setEnabled(false);
        spinnerEscala.setEnabled(false);
        spinnerRotacao.setEnabled(false);
        adicionarFrameBtn.setEnabled(false);
        duplicarFrameBtn.setEnabled(false);
        corJCB.setEnabled(false);
    }
}
