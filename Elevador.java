public class Elevador {
    private int totalAndares = 10;
    private int andarAtual;
    private boolean portaAberta;


    //construtor
    public Elevador() {

        this.andarAtual = 0;
        this.portaAberta = false;
    }

    //abrir porta
    public void abrirPorta() {
        portaAberta = true;
    }

    //fechar porta
    public void fecharPorta() {
        portaAberta = false;
    }

    public void subirAndar() {
        if (portaAberta) {
            System.out.println("Feche a porta primeiro");

        } else if (andarAtual < totalAndares) {
            andarAtual++;
            System.out.println("subir para " + andarAtual);
        } else {
            System.out.println("ultimo andar");
        }
    }

    public void descerAndar() {
        if (portaAberta) {
            System.out.println("Feche a porta primeiro");

        } else if (andarAtual > 0) {
            andarAtual--;
            System.out.println("descer para " + andarAtual);

        } else {
            System.out.println("terreo");
        }
    }

    public void mostrarAndarAtual() {
        System.out.println("voce esta no andar " + andarAtual);
    }
    public void verificarPorta() {
        if (portaAberta) {
            System.out.println("Porta aberta");
        } else {
            System.out.println("Porta fechada");
        }
    }
}