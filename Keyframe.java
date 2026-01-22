import java.awt.Color;

public class Keyframe 
{
    public int x, y, largura, altura, opacidade;
    public double escala, rotacao;
    public Color cor;

    public Keyframe(int x, int y, int largura, int altura, double rotacao, double escala, Color cor, int opacidade)
    {
        this.x = x;
        this.y = y;
        this.largura = largura;
         this.altura = altura; 
         this.rotacao = rotacao;
         this.escala = escala;
         this.cor = cor; 
         this.opacidade = opacidade;
    }

    @Override
    public String toString()
    {
        return String.format(
            "Keyframe[Posição=(%d,%d), Tamanho=%dx%d, Rotação=%.1f°, Escala=%.2f, Opacidade=%d%%]",
            x, y, largura, altura, rotacao, escala, cor, opacidade
        );
    }
}
