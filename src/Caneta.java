public class Caneta {

    public String modelo;
    public String cor;
    float ponta;
    float carga;
    boolean closed;

    void status(){

    }

    void rabiscar(){

        if (this.closed) System.out.println("ERRO, não posso rabiscar, abre a caneta");
        else System.out.println("Rabiscando...");

    }
    void tampar(){
        this.closed = true;
    }

    void destampar(){
        this.closed = false;
    }
}
