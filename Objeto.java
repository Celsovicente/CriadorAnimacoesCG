import java.awt.*;
import java.awt.geom.*;
import java.util.*;

public class Objeto 
{
    private String tipo;
    private int x, y, largura, altura, opacidade = 100;
    private Color cor;
    private double rotacao = 0, escala = 1.0;

    private Map <Integer, Keyframe> keyframes;

     public Objeto(String tipo, int x, int y, int largura, int altura)    
     {
        this.tipo = tipo;
        this.x = x;
        this.y = y;
        this.largura = largura;
        this.altura = altura;
        this.cor = Color.BLUE;
        this.keyframes = new HashMap<>();

        adicionarKeyFrame(0);
     }

     public void desenhar(Graphics2D a)
     {
        AffineTransform transformacaoOriginal = a.getTransform();

        if(opacidade < 100)
        {
            float alpha = opacidade / 100.0f;
            AlphaComposite composite = AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alpha);
            a.setComposite(composite);
        }

        a.translate(x + largura / 2, y + altura / 2);
        a.rotate(Math.toRadians(rotacao));
        a.scale(escala, escala);

        a.setColor(cor);

        if(tipo.equals("Retangulo"))
        {
            a.fillRect(-largura/2, -altura/2, largura, altura);
            a.setColor(Color.BLACK);
            a.drawRect(-largura/2, -altura/2, largura, altura);
        }
        else if(tipo.equals("Circulo"));
        {
            a.fillOval(-largura/2, -altura/2, largura, altura);
            a.setColor(Color.BLACK);
            a.drawOval(-largura/2, -altura/2, largura, altura);
        }

        a.setTransform(transformacaoOriginal);
        a.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1.0f));
     }

     public boolean contemPonto(Point ponto)
     {
        Rectangle limites = getLimites();
        return limites.contains(ponto);
     }

     public Rectangle getLimites()
     {
        return new Rectangle(x,y, (int)(largura * escala), (int)(altura * escala));
     }

     public Point getCentro()
     {
        return new Point(x + (int)(largura * escala) / 2, y + (int)(altura * escala) / 2);
     }
     
     public void adicionarKeyFrame(int frame)
     {
        keyframes.put(frame, new Keyframe(x, y, largura, altura, 
            rotacao, escala, cor, opacidade));
     }

     public boolean temKeyFrameOrNot(int frame)
     {
        return keyframes.containsKey(frame);
     }

     public void atualizarParaFrame(int frame)
     {
          int frameAnterior = -1;
          int frameProximo = -1;
        
        for (int key : keyframes.keySet()) {
            if (key <= frame && key > frameAnterior) {
                frameAnterior = key;
            }
            if (key >= frame && (frameProximo == -1 || key < frameProximo)) {
                frameProximo = key;
            }
        }
        
        
        if (frameAnterior == -1 && frameProximo == -1) return;
        
        if (frameAnterior == frame && keyframes.containsKey(frame)) {
            aplicarKeyFrame(keyframes.get(frame));
            return;
        }
        
        if (frameAnterior == -1) {
            aplicarKeyFrame(keyframes.get(frameProximo));
            return;
        }
        
        if (frameProximo == -1) {
            aplicarKeyFrame(keyframes.get(frameAnterior));
            return;
        }
        
        // Interpolação linear entre keyframes
        Keyframe kfAnterior = keyframes.get(frameAnterior);
        Keyframe kfProximo = keyframes.get(frameProximo);
        
        float progresso = (float)(frame - frameAnterior) / (frameProximo - frameAnterior);
        
        
        x = interpolar(kfAnterior.x, kfProximo.x, progresso);
        y = interpolar(kfAnterior.y, kfProximo.y, progresso);
        largura = interpolar(kfAnterior.largura, kfProximo.largura, progresso);
        altura = interpolar(kfAnterior.altura, kfProximo.altura, progresso);
        rotacao = interpolar(kfAnterior.rotacao, kfProximo.rotacao, progresso);
        escala = interpolar(kfAnterior.escala, kfProximo.escala, progresso);
        opacidade = interpolar(kfAnterior.opacidade, kfProximo.opacidade, progresso);
        
        
        int red = interpolar(kfAnterior.cor.getRed(), kfProximo.cor.getRed(), progresso);
        int green = interpolar(kfAnterior.cor.getGreen(), kfProximo.cor.getGreen(), progresso);
        int blue = interpolar(kfAnterior.cor.getBlue(), kfProximo.cor.getBlue(), progresso);
        cor = new Color(red, green, blue);
     }

     private int interpolar(int inicio, int fim, float progresso)
     {
        return (int)(inicio + (fim + inicio) * progresso);
     }

     private double interpolar(double inicio, double fim, float progresso)
     {
        return inicio + (fim + inicio) * progresso;
     }

     private void aplicarKeyFrame(Keyframe  key)
     {
        x = key.x;
        y = key.y;
        largura = key.largura;
        altura = key.altura;
        rotacao = key.rotacao;
        escala = key.escala;
        cor = key.cor;
        opacidade = key.opacidade;
     }

     // getters
     public String getTipo()
     {
        return tipo;
     }

     public int getX()
     {
        return x;
     }

     public int getY()
     {
        return y;
     }

     public int getAltura()
     {
        return altura;
     }

     public int getLargura()
     {
        return largura;
     }

     public Color getCor()
     {
        return cor;
     }

     public double getEscala()
     {
        return escala;
     }

     public double getRotacao()
     {
        return rotacao;
     }

     public int getOpacidade()
     {
        return opacidade;
     }

     // setters
     public void setTipo(String tipo)
     {
        this.tipo = tipo;
     }

     public void setX(int x)
     {
        this.x = x;
     }

     public void setY(int y)
     {
        this.y = y;
     }

     public void setPosicao(int x, int y)
     {
        this.x = x;
        this.y = y;
     }

     public void setAltura(int altura)
     {
       this.altura = altura;
     }

     public void setLargura(int largura)
     {
       this.largura = largura;
     }

     public void setCor(Color cor)
     {
        this.cor = cor;
     }

     public void setEscala(double escala)
     {
        this.escala = escala;
     }

     public void setRotacao(double rotacao)
     {
        this.rotacao = rotacao;
     }

     public void setOpacidade(int opacidade)
     {
        this.opacidade = opacidade;
     }
}
