import java.awt.*;
import java.awt.geom.*;
import java.util.*;

public class Objeto 
{
   private String tipo;
   private int x, y, largura, altura, opacidade = 100;
   private Color cor;
   private double rotacao = 0, escala = 1.0;

   private Map<Integer, Keyframe> keyframes;

   public Objeto(String tipo, int x, int y, int largura, int altura) 
   {
        this.tipo = tipo.toLowerCase();
        this.x = x;
        this.y = y;
        this.largura = largura;
        this.altura = altura;
        this.cor = Color.BLUE;
        this.keyframes = new HashMap<>();

        adicionarKeyFrame(0);
   }

   public void desenhar(Graphics2D grafico) 
   {
        AffineTransform original = grafico.getTransform();
        Composite compOriginal = grafico.getComposite();

        if (opacidade < 100) 
        {
            grafico.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, opacidade / 100f));
        }

        grafico.translate(x + largura / 2, y + altura / 2);
        grafico.rotate(Math.toRadians(rotacao));
        grafico.scale(escala, escala);

        grafico.setColor(cor);

        if (tipo.equals("retangulo")) 
         {
            grafico.fillRect(-largura / 2, -altura / 2, largura, altura);
            grafico.setColor(Color.BLACK);
            grafico.drawRect(-largura / 2, -altura / 2, largura, altura);
         } 
        else if (tipo.equals("circulo")) 
         {
            grafico.fillOval(-largura / 2, -altura / 2, largura, altura);
            grafico.setColor(Color.BLACK);
            grafico.drawOval(-largura / 2, -altura / 2, largura, altura);
         }

        grafico.setTransform(original);
        grafico.setComposite(compOriginal);
   }

    public boolean contemPonto(Point p) 
    {
        return getLimites().contains(p);
    }

    public Rectangle getLimites() 
    {
        return new Rectangle(x, y, (int) (largura * escala), (int) (altura * escala));
    }

    public Point getCentro() 
    {
        return new Point( x + (int) (largura * escala) / 2, y + (int) (altura * escala) / 2);
    }

    public void adicionarKeyFrame(int frame) 
    {
        keyframes.put(frame, new Keyframe( x, y, largura, altura, 
         rotacao, escala, cor, opacidade));
    }

    public boolean temKeyFrame(int frame) 
    {
      return keyframes.containsKey(frame);
    }

    public void atualizarParaFrame(int frame) 
    {

        int anterior = -1, proximo = -1;

        for (int f : keyframes.keySet()) 
         {
            if (f <= frame && f > anterior) 
               anterior = f;
            if (f >= frame && (proximo == -1 || f < proximo)) 
               proximo = f;
        }

        if (anterior == -1 && proximo == -1) 
            return;

        if (anterior == frame) 
         {
            aplicarKeyFrame(keyframes.get(frame));
            return;
        }

        if (anterior == -1) 
        {
            aplicarKeyFrame(keyframes.get(proximo));
            return;
        }

        if (proximo == -1) 
         {
            aplicarKeyFrame(keyframes.get(anterior));
            return;
        }

        Keyframe k1 = keyframes.get(anterior);
        Keyframe k2 = keyframes.get(proximo);

        float t = (float) (frame - anterior) / (proximo - anterior);

        x = interpolar(k1.x, k2.x, t);
        y = interpolar(k1.y, k2.y, t);
        largura = interpolar(k1.largura, k2.largura, t);
        altura = interpolar(k1.altura, k2.altura, t);
        rotacao = interpolar(k1.rotacao, k2.rotacao, t);
        escala = interpolar(k1.escala, k2.escala, t);
        opacidade = interpolar(k1.opacidade, k2.opacidade, t);

        cor = new Color(
                interpolar(k1.cor.getRed(), k2.cor.getRed(), t),
                interpolar(k1.cor.getGreen(), k2.cor.getGreen(), t),
                interpolar(k1.cor.getBlue(), k2.cor.getBlue(), t)
        );
    }

   private int interpolar(int a, int b, float t) 
   {
        return (int) (a + (b - a) * t);
   }

   private double interpolar(double a, double b, float t) 
   {
        return a + (b - a) * t;
   }

   private void aplicarKeyFrame(Keyframe k) 
   {
        x = k.x;
        y = k.y;
        largura = k.largura;
        altura = k.altura;
        rotacao = k.rotacao;
        escala = k.escala;
        cor = k.cor;
        opacidade = k.opacidade;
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

   public int getLargura() 
   { 
      return largura; 
   }
   
   public int getAltura() 
   { 
      return altura; 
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

   public Color getCor() 
   { 
      return cor; 
   }

    // setters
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
    
    public void setLargura(int largura) 
   { 
       this.largura = largura; 
   }

   public void setAltura(int altura) 
   { 
      this.altura = altura; 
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

   public void setCor(Color cor) 
   { 
      this.cor = cor; 
   }
}
