package main;

public class Ponto {
    private int x;
    private  int y;

    public Ponto(int x, int y){
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    @Override
    public String toString() {
        return "("+ this.x +", "+ this.y +")";
    }

    public int compareTo(Ponto outro) {
        if (this.x != outro.x) {
            return Integer.compare(this.x, outro.x); // Primeiro compara o X
        }
        return Integer.compare(this.y, outro.y);     // Se o X for igual, o Y desempata!
    }

    public String chave(){
        return this.x+","+this.y;
    }

}
